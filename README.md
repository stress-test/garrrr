# AI Gartic Painter (Android)

Android project skeleton for a sketch-to-image / Gartic-style drawing app.

## Current status

- Jetpack Compose drawing canvas
- Brush color and size controls
- Clear canvas
- Prompt input and AI action placeholder
- GitHub Actions workflow that builds a debug APK

**Important:** The AI generation button is currently a placeholder. It does not run an image-generation model yet. A real sketch-to-image engine requires integrating a model/runtime (for example, Stable Diffusion + a suitable ControlNet model), model files, and device-memory/performance handling.

## Build locally

Requires JDK 17 and Gradle 8.4.

```bash
gradle assembleDebug
```

APK output:

```text
app/build/outputs/apk/debug/app-debug.apk
```

You can also open this folder in Android Studio and sync the Gradle project.

## Build on GitHub

1. Create a new GitHub repository.
2. Upload the contents of this folder (not the ZIP file itself).
3. Open **Actions** and select the Android CI workflow.
4. Download `app-debug` from the successful workflow run's Artifacts section.

## Project details

- Kotlin
- Android Gradle Plugin 8.2.2
- Jetpack Compose
- Minimum Android SDK: 26
- Compile/Target SDK: 34
