# W2Gather Security & Threat Model

## Assets

- Local media files (accessed only through user-granted SAF URIs)
- Room access tokens
- Chat messages
- Watch history (on-device only)

## Threat model

| Threat | Mitigation |
| --- | --- |
| Unauthorized participant issues host commands | Server and peers validate `role == HOST` for every mutating event |
| Token theft / replay | Cryptographically random tokens (≥128 bits), room-scoped, expiring |
| Room guessing | 6-char room codes are only discoverable within the room's lifetime; joining still requires the token/password |
| Path traversal in local file sharing | Resolve URIs through SAF; reject any path outside the granted document tree |
| Malicious media URL | Only `http`/`https` allowed; no `file://`, `content://` injection from remote peers |
| Secrets leaking into logs | Never log tokens, URLs with credentials, or headers |
| Backend secret extraction | No backend secrets in the APK; all secrets live in server env vars |
| Plaintext local WebSocket interception | **Documented, not hidden:** offline mode over LAN is *not* encrypted. It is intended for trusted home/hotspot networks. Do not use on public Wi-Fi. |

## Offline mode caveat

Local WebSocket traffic is **plain `ws://`** and is unencrypted. Anyone on the same network who
knows the room code could observe or inject traffic. Mitigations applied:

- Short-lived room codes
- Token-authenticated joins
- Host-only command validation

For untrusted networks, use **Online mode** over WSS.

## Online mode

- HTTPS/WSS only in production.
- Tokens delivered over REST, then used as the WebSocket auth header/query.
- Server enforces: one host per room, host-only mutations, rate limits per connection.
- Input validation on every field (length, enum, numeric ranges).

## Android specifics

- `READ_MEDIA_VIDEO` / SAF — no broad storage access beyond what the user picks.
- No `android:exported="true"` components other than the launcher activity.
- Network security config should restrict cleartext to `localhost`/LAN in a future release.
- Room server (offline) runs only while the host's room screen/foreground service is active.

## Reporting

Open a private security advisory on the repository instead of a public issue.
