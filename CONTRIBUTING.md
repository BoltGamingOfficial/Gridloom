# Contributing to Gridloom

Thanks for helping improve Gridloom.

## Source of truth

- The browser game lives in the root `index.html`.
- The Android project under `android/` is a thin WebView wrapper around that same HTML.
- Gradle copies the root HTML into the Android assets directory during `preBuild`. Do not maintain a separate hand-edited copy under `android/app/src/main/assets`.

## Changes

Keep gameplay changes self-contained and avoid adding remote runtime dependencies. Preserve touch interaction, responsive layout, local save behavior, and keyboard support when changing the game.

For Android changes, keep the WebView locked to the bundled `file:///android_asset/` content. Do not add the Internet permission unless the project has a clearly documented feature that genuinely needs network access.

## Verify

1. Open `index.html` in a current desktop or mobile browser and test placing pieces, clearing rows and columns, and restarting.
2. Check that the best score and an in-progress round persist after a reload.
3. Build the Android debug APK with JDK 17, Android SDK platform 35, and Gradle 8.9:

   ```bash
   cd android
   gradle --no-daemon :app:assembleDebug
   ```

4. Install and launch the resulting APK on an Android device or emulator and verify the same gameplay flow.

Pull requests should describe the behavior change and include reproduction steps for bug fixes.
