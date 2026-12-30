# NOVA Launcher

NOVA is an independent Android launcher built around a dark, technical visual identity. NOVA Academy is integrated into the launcher as a local-first learning workspace.

## Implemented foundation

### Launcher
- Registers as an Android HOME activity.
- Discovers installed launchable applications and launches them.
- Searchable application matrix with application icons.
- Home dashboard with live clock and date.
- Quick-access app grid with persistent long-press pinning.
- Configurable quick-access grid density (3–6 columns).
- Dark NOVA design system and dedicated settings screen.

### NOVA Academy
- Local Room database for subjects, concepts, recall cards, attempts and mistakes.
- Subject and concept creation.
- Recall-card creation and due-card queue.
- Four-level recall grading with interval scheduling.
- Mistake journal with resolution status.
- Basic learning-attempt and accuracy summaries.

## Build and verification

Requirements: JDK 17, Android SDK Platform 35 and Gradle 8.9.

Run unit tests and build the debug and release variants:

```bash
gradle testDebugUnitTest assembleDebug assembleRelease
```

Outputs:
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`
- Release APK: `app/build/outputs/apk/release/app-release-unsigned.apk`

The release APK is intentionally unsigned until a production signing key is configured. Never commit a private signing key to this repository.

GitHub Actions runs unit tests and assembles both APK variants. The debug APK is suitable for device verification; the unsigned release APK is a build artifact, not a distributable production package.

## Not yet implemented

NOVA is not yet a finished production launcher. Advanced Android widget hosting, configurable gesture mapping, icon packs, wallpaper picker, drag-and-drop home layout, app hiding, notification badges, robust backup/restore, database migrations, accessibility validation and cloud synchronisation remain future work. AI tutoring, automated proof grading and automatic concept extraction are not claimed features.

Development continues on feature branches. Keep `main` stable until build, tests, security review and real-device verification have passed.
