# MyQuizApp

An Android quiz application built in Java with Gradle.

## Features

- Interactive multiple-choice quiz interface
- Score tracking as you answer questions
- Clean, simple UI for a smooth quiz-taking experience

> Update this list with the actual features your app supports (categories, timers, difficulty levels, high scores, etc.).

## Tech Stack

- **Language:** Java
- **Build tool:** Gradle (Kotlin DSL)
- **Platform:** Android

## Getting Started

### Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable version recommended)
- JDK 11 or higher
- An Android device or emulator running a compatible Android version

### Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/Sneheelvirale/MyQuizApp.git
   ```
2. Open the project in Android Studio.
3. Let Gradle sync and download the required dependencies.
4. Run the app on an emulator or a connected physical device using the **Run** button, or:
   ```bash
   ./gradlew installDebug
   ```

## Building from the Command Line

```bash
# Build a debug APK
./gradlew assembleDebug

# Run unit tests
./gradlew test
```

The generated APK will be located in `app/build/outputs/apk/`.

## Project Structure

```
MyQuizApp/
├── app/                  # Main application module (source code, resources)
├── gradle/               # Gradle wrapper files
├── build.gradle.kts      # Top-level build configuration
├── settings.gradle.kts   # Project settings
└── gradle.properties     # Gradle configuration properties
```

## Contributing

Contributions, issues, and feature requests are welcome. Feel free to check the [issues page](https://github.com/Sneheelvirale/MyQuizApp/issues) if you'd like to help improve the app.

## License

No license has been specified yet. Consider adding one (e.g. MIT) so others know how they can use this project.

## Author

**Sneheel Virale**
[GitHub](https://github.com/Sneheelvirale)
