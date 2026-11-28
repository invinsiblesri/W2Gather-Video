# W2Gather Sync Protocol

Protocol version: **1**

Shared by offline (local WebSocket) and online (backend WebSocket) transports.

## Envelope

```json
{
  "protocolVersion": 1,
  "type": "PLAYBACK_STATE",
  "roomId": "VX1025",
  "sequence": 105,
  "positionMs": 2730000,
  "isPlaying": true,
  "playbackSpeed": 1.0,
  "timestamp": 1795600000000
}
```

| Field | Type | Notes |
| --- | --- | --- |
| `protocolVersion` | int | Reject mismatches with a clear error |
| `type` | string | Event type (below) |
| `roomId` | string | Room scope |
| `sequence` | int | Monotonic per room; drop stale/duplicate |
| `positionMs` | long | Authoritative host position |
| `isPlaying` | bool | Play/pause state |
| `playbackSpeed` | float | 0.25 – 4.0 |
| `timestamp` | long | Host monotonic clock (ms) |

## Event types

| Type | Direction | Purpose |
| --- | --- | --- |
| `ROOM_STATE` | Host → all | Full room snapshot on join |
| `PLAYBACK_STATE` | Host → all | Periodic authoritative position |
| `PLAYBACK_COMMAND` | Host → all | play / pause / seek / speed / media change |
| `PLAYBACK_REQUEST` | Participant → Host | Ask to play, pause, seek, change speed or movie |
| `REQUEST_RESOLVED` | Host → all | `APPROVED` / `REJECTED` / `EXPIRED` / `CANCELLED` |
| `CHAT_MESSAGE` | Any → all | Room chat (rate-limited) |
| `PARTICIPANT_JOINED` | Server → all | Participant list update |
| `PARTICIPANT_LEFT` | Server → all | Participant list update |
| `PARTICIPANT_REMOVED` | Host → target | Kick |
| `PING` / `PONG` | Both | Clock-offset estimation |
| `ERROR` | Server → client | Structured error |

## Synchronization algorithm

1. **Clock offset** — estimate `offset = hostMonotonic - localMonotonic` from PING/PONG round trips;
   keep a rolling median. Never trust wall clocks alone.
2. **Target position** — `target = positionMs + (isPlaying ? (now - timestamp) * speed : 0)`.
3. **Drift** — `drift = localPosition - target`.
4. **Correction**:
   - `|drift| < 150 ms` → ignore (imperceptible).
   - `150 ms ≤ |drift| < 1000 ms` → gradual speed nudge (e.g. 1.02×) until aligned.
   - `|drift| ≥ 1000 ms` → hard seek, debounced to at most once per 2 s to avoid buffering loops.
5. **Join** — participant prepares media source and buffers before the first alignment seek.
6. **Reconnect** — request `ROOM_STATE`, re-estimate offset, then apply rule 4.

## Ordering rules

- `sequence` must strictly increase; older events are discarded.
- Sequence gaps trigger a `ROOM_STATE` resync request.
- Host is authoritative; participants never mutate playback state locally except for local
  audio/subtitle preferences.

## Request lifecycle

```
PENDING ──► APPROVED ──► (host applies, then broadcasts PLAYBACK_STATE)
   │
   ├──► REJECTED
   ├──► EXPIRED (timeout)
   └──► CANCELLED (by requester)
```

A participant must never apply an approved request itself — only the host's resulting
`PLAYBACK_STATE` is authoritative.
