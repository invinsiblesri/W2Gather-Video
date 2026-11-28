# W2Gather

**Native Android movie player with offline & online Watch Together.**

Built with Kotlin, Jetpack Compose, Material 3 and AndroidX Media3 ExoPlayer. Modern Glass dark UI, native bottom navigation and cinematic loading.

[![Download APK](https://img.shields.io/badge/Download-W2Gather.apk-3B82F6?style=for-the-badge&logo=android&logoColor=white)](https://github.com/invinsiblesri/W2Gather-Video/releases/latest/download/W2Gather.apk)
[![Release](https://img.shields.io/github/v/release/invinsiblesri/W2Gather-Video?style=for-the-badge&color=EF4444)](https://github.com/invinsiblesri/W2Gather-Video/releases/latest)

---

## ⬇️ Download the app

### Direct download link

**➡️ https://github.com/invinsiblesri/W2Gather-Video/releases/latest/download/W2Gather.apk**

That link always serves the newest APK. Prefer a versioned file?

| Build | Download |
| --- | --- |
| Latest (always current) | [`W2Gather.apk`](https://github.com/invinsiblesri/W2Gather-Video/releases/latest/download/W2Gather.apk) |
| v1.0.0 | [`v1.0.0` release page](https://github.com/invinsiblesri/W2Gather-Video/releases/tag/v1.0.0) |
| All releases | https://github.com/invinsiblesri/W2Gather-Video/releases |

### Install on your phone

1. Tap the download link above on your Android device.
2. Open the downloaded `W2Gather.apk`.
3. If prompted, allow **"Install unknown apps"** for your browser or file manager
   (Settings → Apps → Special app access → Install unknown apps).
4. Tap **Install**, then **Open**.

> Requires **Android 7.0 (API 24)** or newer. This is a debug-signed build for testing —
> Android may show a Play Protect warning; choose *Install anyway*.

---

## Features

- **Modern Glass UI** — deep navy/black background, translucent surfaces, electric blue accent, cinematic red secondary, native bottom navigation.
- **Home** — W2Gather branding, guest identity, quick actions, Continue Watching, recently played.
- **Library** — local movie library entry point with storage-access-framework browsing.
- **Online URL player** — paste a direct media URL (MP4, MKV, M3U8/HLS, DASH, TS) and stream without downloading the whole file.
- **Watch Together** — create offline (local Wi-Fi/hotspot) or online rooms, join a room, host & participant roles.
- **History** — Continue Watching, recently played, resume playback.
- **Settings** — playback, appearance, networking, privacy and about sections.

## Tech stack

| Layer | Technology |
| --- | --- |
| Language / UI | Kotlin, Jetpack Compose, Material 3 |
| Playback | AndroidX Media3 ExoPlayer (HLS + DASH) |
| Navigation | Jetpack Navigation Compose |
| Persistence | Room, DataStore |
| DI | Hilt |
| Media | Coil, ZXing (QR invitations) |
| Backend | Node.js + TypeScript, WebSockets (planned) |

## Project structure

```
W2Gather/
├── android/                 # Native Android app (Gradle project)
│   ├── app/
│   │   └── src/main/java/com/w2gather/app/
│   │       ├── MainActivity.kt
│   │       ├── W2GatherRoot.kt          # Nav host + bottom navigation
│   │       ├── navigation/              # Screen routes
│   │       ├── ui/theme/                # Modern Glass theme
│   │       └── feature/
│   │           ├── home/
│   │           ├── library/
│   │           ├── player/              # Online URL + player
│   │           ├── watchtogether/
│   │           ├── history/
│   │           └── settings/
│   ├── gradle/libs.versions.toml
│   ├── build.gradle.kts
│   └── settings.gradle.kts
├── dist/                    # Prebuilt APK for direct download
├── docs/                    # Architecture & protocol docs
└── README.md
```

## Build from source

**Requirements:** JDK 17+, Android SDK Platform 36, Android Build Tools 36.x.

```bash
cd android

# Debug APK
./gradlew assembleDebug

# Run unit tests
./gradlew test

# Lint
./gradlew lint
```

Output: `android/app/build/outputs/apk/debug/app-debug.apk`

### Release build (signed)

```bash
# 1. Create a keystore
keytool -genkeypair -v -keystore w2gather-release.jks \
  -alias w2gather -keyalg RSA -keysize 4096 -validity 10000

# 2. Add signing config to android/app/build.gradle.kts or ~/.gradle/gradle.properties
#    W2G_RELEASE_STORE_FILE=/absolute/path/w2gather-release.jks
#    W2G_RELEASE_STORE_PASSWORD=****
#    W2G_RELEASE_KEY_ALIAS=w2gather
#    W2G_RELEASE_KEY_PASSWORD=****

# 3. Build
./gradlew assembleRelease
```

> Never commit the keystore or its passwords.

## Roadmap

| Milestone | Status |
| --- | --- |
| 1. Project foundation & architecture | ✅ Done |
| 2. Modern Glass design system & navigation | ✅ Done |
| 3. Local library & metadata | 🚧 In progress |
| 4. Media3 standalone player | 🚧 In progress |
| 5. Direct URL playback | 🚧 In progress |
| 6. History & Continue Watching | 🚧 In progress |
| 7. Room architecture & sync protocol | ⏳ Planned |
| 8. Offline Watch Together | ⏳ Planned |
| 9. Online backend (Node/TS) | ⏳ Planned |
| 10. Online Watch Together | ⏳ Planned |
| 11. Request approval, chat, participants | ⏳ Planned |
| 12. Diagnostics & advanced player | ⏳ Planned |
| 13. Security & performance | ⏳ Planned |
| 14. QA & real-device testing | ⏳ Planned |
| 15. Release & deployment docs | ⏳ Planned |

## Known limitations

- This build is a **debug-signed test build**, not Play Store ready.
- Local library scanning, full Media3 player controls and room synchronization are still being implemented.
- Online Watch Together requires the backend service, which is not yet deployed.
- HDR / Dolby Vision / DTS-HD playback depends on device codec support.

## Documentation

Additional documents live in [`docs/`](docs/):

- `ARCHITECTURE.md` — module layout and layering
- `SYNC_PROTOCOL.md` — playback synchronization events
- `SECURITY.md` — threat model and token handling
- `DEPLOYMENT.md` — backend deployment guide

## Contributing

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature/my-feature`.
3. Commit your changes and open a pull request.

## License

MIT — see [LICENSE](LICENSE).

---

Made with ❤️ for movie nights, together.
