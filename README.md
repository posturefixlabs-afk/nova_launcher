# NOVA Launcher

NOVA is an independent Android launcher built around a distinctive obsidian-and-cyan visual language. NOVA Academy is an integrated, mastery-first learning environment.

## Current milestone

**NOV-001 — Foundation**

- Kotlin + Jetpack Compose Android application.
- Declares itself as an Android HOME launcher.
- Initial NOVA home screen and searchable application drawer.
- Academy entry screen and Room persistence foundation for subjects.
- Dark Obsidian design tokens.

## Build

Open the repository in Android Studio and allow Gradle to sync. The project targets Android 15 (API 35), with Android 8.0 (API 26) as its minimum supported version.

From a machine with the Android SDK and Gradle 8.9 installed:

```bash
gradle assembleDebug
```

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Architecture

- `app`: Android launcher entry point and app composition.
- `ui`: Compose screens and NOVA design system.
- `data`: launcher app models and local Academy persistence.
- Academy learning logic will be separated from UI as the next milestones are implemented.

## Development

Work happens on feature branches. The default `main` branch is kept stable.
