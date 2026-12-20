# TONY — Personal AI Voice Assistant (Native Android)

This is the native **Kotlin + Jetpack Compose** Android project for **TONY**, built milestone-by-milestone using only an Android phone and GitHub Actions cloud builds.

## Current Milestone: M0 — Foundation & Cloud APK Build

### Build Stack (Verified Compatible)
- **Android Gradle Plugin**: `8.7.3`
- **Gradle**: `8.9`
- **Kotlin**: `2.0.21` (with bundled Compose compiler plugin)
- **JDK**: `17` (Temurin)
- **Compose BOM**: `2024.12.01`
- **compileSdk / targetSdk**: `35` (Android 15)
- **minSdk**: `26` (Android 8.0)

### How to Build the APK Using Only Your Android Phone
1. Create a **new GitHub repository** named `tony-android` (set to **Public** for free unlimited GitHub Actions minutes, or **Private** within free monthly minutes).
2. Add every file from this folder using the **exact same path** (for example: `.github/workflows/android-build.yml`, `app/build.gradle.kts`, etc.).
3. Open the **Actions** tab in your GitHub repo.
4. Select **Build TONY Android APK** and tap **Run workflow** (it also runs automatically on push to `main`).
5. Wait ~3–6 minutes for the green checkmark.
6. Open the completed workflow run, scroll to **Artifacts**, and tap **TONY-debug-apk** to download the ZIP.
7. Extract `app-debug.apk` on your phone using your Files app, tap it, allow "Install unknown apps" if prompted, and open **TONY**.

### M0 Test Checklist
- [ ] GitHub Actions workflow **Build TONY Android APK** finishes with a green checkmark.
- [ ] Artifact **TONY-debug-apk** downloads and contains `app-debug.apk`.
- [ ] APK installs on your Android phone without parse errors.
- [ ] App launcher shows the black/cyan **TONY** orb icon.
- [ ] Opening **TONY** displays the black screen, pulsing cyan/blue orb, and your real phone model + Android version.
- [ ] Rotating or closing/reopening the app does not crash.
