# W2Gather — Native Android Movie Player & Watch Together

W2Gather is a native Android movie player with offline and online Watch Together functionality, built with Kotlin, Jetpack Compose, Material 3, and AndroidX Media3 ExoPlayer.

## Download

- **Direct APK download:** [W2Gather Debug APK](https://github.com/invinsiblesri/W2Gather-Video/releases/latest/download/app-debug.apk)
- Latest release: https://github.com/invinsiblesri/W2Gather-Video/releases/latest

## Features (current build)

- Modern Glass dark UI with native bottom navigation (Home, Library, Watch Together, History, Settings)
- Home screen with branding, quick actions, and Continue Watching empty state
- Local library placeholder (SAF-based file picker coming)
- Online direct URL player screen (paste a direct media URL)
- Watch Together screens (offline & online room creation / join)
- Watch history screen
- Settings screen

## Build from source

Requirements: JDK 17+, Android SDK 36, Gradle 9.x.

`ash
cd android
./gradlew assembleDebug
`

APK output: ndroid/app/build/outputs/apk/debug/app-debug.apk

## Tech stack

- Kotlin, Jetpack Compose, Material 3
- AndroidX Media3 ExoPlayer (HLS, DASH)
- Room, Hilt, Jetpack Navigation, DataStore
- Coil, ZXing (QR)

## Repository

https://github.com/invinsiblesri/W2Gather-Video

## License

MIT
