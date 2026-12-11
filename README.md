# Gridloom

**A colorful, touch-friendly block puzzle for the web and Android.**

Gridloom is a self-contained puzzle game: place the three available shapes on an 8 × 8 board, complete full rows and columns to clear them, and build a high score with consecutive clears. The original game is the root-level `index.html`; the Android app is a lightweight native WebView shell that loads that same HTML from the APK's bundled assets.

<p align="center">
  <a href="https://github.com/BoltGamingOfficial/Gridloom/releases/latest"><strong>Download the latest Android APK</strong></a>
  ·
  <a href="https://github.com/BoltGamingOfficial/Gridloom/releases">All releases</a>
</p>

## Play

- **Browser:** open `index.html` locally, or visit the GitHub Pages site after Pages is enabled for this repository.
- **Android:** download `Gridloom-Android.apk` from the [latest release](https://github.com/BoltGamingOfficial/Gridloom/releases/latest), then install it on your device.

The game is designed to work offline. Its HTML, CSS, JavaScript, and embedded display font are bundled together; gameplay does not require a remote API or account.

## How to play

1. Drag one of the three pieces from the tray onto the 8 × 8 board.
2. Fill a complete horizontal row or vertical column to clear it.
3. Place pieces thoughtfully: a piece must fit entirely in empty cells.
4. Keep clearing lines to build a combo and increase your score.
5. The round ends when none of the remaining pieces can be placed.

The game includes a score and best-score display, animated placements and clears, combo feedback, sound and vibration controls, and a settings panel. Progress and preferences are saved in browser storage on the device.

## Features

- Responsive, touch-first canvas gameplay with mouse and keyboard support.
- 8 × 8 board and a tray of three pieces.
- Row and column clearing, score bonuses, combo tracking, and game-over flow.
- Best score and in-progress game persistence using `localStorage`.
- Sound effects, optional vibration, and adjustable settings.
- Reduced-motion support and a compact mobile layout.
- Self-contained web build with the Lilita One display font embedded in the HTML.
- Android package that runs the same game locally in Android System WebView.

## Android APK

The repository includes an Android project under `android/`. A GitHub Actions workflow builds an installable debug APK whenever code is pushed to `main` (and can also be started manually). On a successful run it creates a GitHub Release and attaches:

`Gridloom-Android.apk`

- [Latest release and APK download](https://github.com/BoltGamingOfficial/Gridloom/releases/latest)
- [Release history](https://github.com/BoltGamingOfficial/Gridloom/releases)
- [Android build workflow](https://github.com/BoltGamingOfficial/Gridloom/actions/workflows/android-release.yml)

The distributed APK is **debug-signed for direct testing/sideloading**. It is not a Play Store production-signed package. Android may ask you to allow installation from the app or browser used to download it. Only install APKs you trust.

### Build the Android app locally

Requirements: JDK 17, Android SDK (platform 35 and Build Tools installed), and Gradle 8.9.

From the repository root:

```bash
cd android
gradle --no-daemon :app:assembleDebug
```

The Gradle pre-build task copies the root `index.html` into the app's Android assets, so the wrapper always packages the repository's current game file. The resulting APK is:

```
android/app/build/outputs/apk/debug/app-debug.apk
```

To set a distinct Android version code:

```bash
gradle --no-daemon -PversionCode=2 :app:assembleDebug
```

### Android implementation

The app is a small Java `Activity` containing an Android `WebView`. JavaScript and DOM storage are enabled for the game; navigation outside the bundled `file:///android_asset/` content is blocked. The application does not request the Internet permission and does not embed a web server or remote site.

## Repository layout

```
.
├── index.html                         # Original, self-contained web game
├── android/
│   ├── settings.gradle.kts
│   ├── build.gradle.kts
│   ├── gradle.properties
│   └── app/
│       ├── build.gradle.kts
│       └── src/main/
│           ├── AndroidManifest.xml
│           ├── java/com/boltgaming/gridloom/MainActivity.java
│           ├── res/drawable/ic_gridloom.xml
│           └── res/values/styles.xml
└── .github/workflows/
    └── android-release.yml            # Build APK and publish GitHub Release
```

## Technology

- HTML5, CSS, and vanilla JavaScript
- Canvas 2D for the board and game effects
- Web Audio API for sound
- Web Vibration API when the device/browser supports it
- Android Java + Android System WebView
- Gradle Kotlin DSL and GitHub Actions for Android packaging

## Notes

- The browser version defaults to English; the settings panel contains the in-game preferences available in the source.
- On Android, audio and vibration behavior depends on device settings and WebView support.
- Clearing app/site storage removes the saved local game state and preferences.
- No source-code license has been assigned in this repository. Do not assume the game source is in the public domain. The embedded Lilita One font is identified in the HTML source as being under the SIL Open Font License 1.1; see [Third-party notices](THIRD_PARTY_NOTICES.md).

## Contributing

Bug reports and focused improvements are welcome through GitHub Issues and Pull Requests. Please include the device/browser details and steps to reproduce gameplay bugs. For Android changes, verify that the APK still loads the root `index.html` and that the app does not introduce unnecessary network permissions.
