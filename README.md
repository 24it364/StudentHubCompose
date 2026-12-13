# Student Hub (Jetpack Compose)

Student Hub rebuilt with Jetpack Compose, Material 3 and Navigation Compose.

## Features
- Single `ComponentActivity` hosting a `NavHost` (routes: `list`, `detail/{id}`, `about`)
- `LazyColumn` list inside a Material 3 `Scaffold` and `TopAppBar`
- Detail route takes an Int id, and the screen loads the resource from `ResourceRepository`
- Reusable composables: `ResourceCard`, `InfoSection`
- Light and dark `ColorScheme`s, following the system theme
- Share button uses `ACTION_SEND` with a chooser and handles missing apps
- No XML layouts; state survives rotation (nav back stack and scroll position are saved)

## Technologies
Kotlin 1.9.24, Compose BOM 2024.06.00, Compose compiler 1.5.14, Navigation Compose 2.7.7, AGP 8.5.2, Gradle 8.7, min SDK 23, target SDK 34.

## Run
1. Open this folder in Android Studio and set Gradle JDK to 17 (Settings > Build Tools > Gradle).
2. Sync, choose an emulator or device, press Run.
3. Test dark mode: emulator Settings > Display > Dark theme.
