# TonyPatcher

Starter Android APK utility project.

## Compatibility
- Minimum Android version: Android 9 (API 28)
- Build: GitHub Actions, no Android Studio required
- Output: `app/build/outputs/apk/debug/app-debug.apk`

## Build APK
1. Open the **Actions** tab in this repository.
2. Select **Build TonyPatcher APK**.
3. Tap **Run workflow** (or push a commit to `main`).
4. Open the completed run and download the `TonyPatcher-debug` artifact.

## Current prototype
The first version can open the Android document picker and select an APK file. It does not modify APKs or bypass app licensing, signatures, or payment protections. Android non-root apps cannot freely patch other installed apps.

## Termux
You can download the built artifact from the GitHub Actions run page using a browser on your phone. Extract the ZIP and install the APK.
