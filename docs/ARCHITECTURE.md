# W2Gather Architecture

## Overview

W2Gather is a **single-module native Android app** (`android/app`) organized by feature packages,
with a separate TypeScript backend planned for online Watch Together.

```
android/app/src/main/java/com/w2gather/app/
├── MainActivity.kt          # Edge-to-edge Compose host
├── W2GatherRoot.kt          # Scaffold + NavHost + bottom navigation
├── navigation/Screens.kt    # Route definitions
├── ui/theme/Theme.kt        # Modern Glass color scheme
└── feature/
    ├── home/                # Home dashboard
    ├── library/             # Local library (SAF)
    ├── player/              # Media3 player + online URL
    ├── watchtogether/       # Room create/join UI
    ├── history/             # Watch history
    └── settings/            # Preferences
```

## Layering

| Layer | Responsibility |
| --- | --- |
| UI (Compose) | Stateless screens, theme, animations |
| ViewModel | UI state (`StateFlow`), event handling |
| Repository | Media sources, history, room transport |
| Data | Room database, DataStore, SAF documents |
| Engine | ExoPlayer instance, sync engine |

Rules:

- **One ExoPlayer instance** per playback session, held in a `ViewModel`/service — never recreated
  during recomposition.
- Screens never touch ExoPlayer directly; they observe state.
- Room and history are the single source of truth for persistence.

## Navigation

`NavHost` with five bottom-navigation destinations (Home, Library, Watch Together, History,
Settings) plus non-tab destinations (Player, Online URL, Room). All tab navigations use
`launchSingleTop` to avoid duplicate back-stack entries.

## Playback engine

- Media3 `ExoPlayer` with `DefaultMediaSourceFactory` (progressive, HLS, DASH).
- `PlayerView` wrapped in `AndroidView`, kept out of recomposition via `remember`.
- Track selection (audio/subtitle) read from `Tracks`; each participant keeps independent
  audio/subtitle choices.
- Playback progress persisted to Room on pause, exit and every 10 s — never per-frame.

## Watch Together

Two transports, one protocol:

| Mode | Transport |
| --- | --- |
| Offline | Local Ktor WebSocket server on host + NSD/mDNS discovery + QR |
| Online | Node.js backend over WSS |

Both emit the same versioned event envelope (see `SYNC_PROTOCOL.md`), so the sync engine is shared.

## Persistence

- **Room**: `history`, `library_entry`, `room_history` tables.
- **DataStore (Preferences)**: settings, accent color, backend URL, recent sources.

## Dependency injection

Hilt modules provide database, repositories and the player engine. Note: Hilt is not yet wired in
the current build (AGP 9 compatibility pending); providers are constructed manually where needed.

## Known constraints

- Debug-signed builds only at this stage.
- Codec support depends on device hardware/software decoders.
- Backend not deployed; online rooms require a running server.
