# Cardora

A clean, scalable native Android application built with **Java**, **XML layouts**, **Material 3**, **ViewBinding**, and **Gradle** for Android Studio.

## App Identity

| Setting | Value |
|---|---|
| **App Name** | Cardora |
| **Application ID / Namespace** | `com.cardora.app` |
| **Debug Application ID** | `com.cardora.app.debug` |
| **Version** | `1.0.0` (`versionCode = 1`) |
| **Minimum SDK** | API 24 (Android 7.0 Nougat) |
| **Target / Compile SDK** | API 35 (Android 15) |
| **Java Version** | Java 17 |
| **Gradle / AGP** | Gradle 9.5.0 / Android Gradle Plugin 9.0.0 |

## Project Structure

```text
Cardora/
├── app/
│   ├── build.gradle                     # Module config, SDKs, ViewBinding, dependencies
│   ├── proguard-rules.pro               # Release shrinking/keep rules
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/cardora/app/
│       │   │   ├── CardoraApp.java      # Custom Application & dependency entry point
│       │   │   ├── core/
│       │   │   │   ├── base/            # BaseActivity and shared screen contracts
│       │   │   │   └── constants/       # AppConstants
│       │   │   ├── data/
│       │   │   │   ├── model/           # Domain models (CardItem)
│       │   │   │   └── repository/      # CardRepository interface + InMemoryCardRepository
│       │   │   └── ui/
│       │   │       ├── main/            # MainActivity + MainViewModel
│       │   │       └── home/            # HomeFragment (starter screen)
│       │   └── res/
│       │       ├── drawable/            # Vector adaptive launcher icon foreground
│       │       ├── layout/              # XML layouts (activity_main, fragment_home)
│       │       ├── mipmap-anydpi-v26/   # Adaptive launcher icon configs
│       │       ├── values/              # Light colors, dimens, strings, Material 3 theme
│       │       ├── values-night/        # Dark Material 3 theme
│       │       └── xml/                 # Backup and data extraction rules
│       ├── test/java/com/cardora/app/   # Local JUnit 4 unit tests
│       └── androidTest/java/com/cardora/app/  # Espresso instrumentation test stub
├── gradle/
│   ├── libs.versions.toml               # Centralized version catalog
│   └── wrapper/
│       └── gradle-wrapper.properties
├── build.gradle                         # Root plugin declarations
├── gradle.properties                    # JVM & AndroidX settings
└── settings.gradle                      # Repository & module configuration
```

## Dependencies

All versions are centralized in `gradle/libs.versions.toml`:

- **AndroidX Core & AppCompat:** `core:1.15.0`, `appcompat:1.7.0`
- **Material 3 UI:** `material:1.12.0`
- **Layouts & Components:** `constraintlayout:2.2.1`, `recyclerview:1.4.0`, `cardview:1.0.0`
- **Activity & Fragment:** `activity:1.9.3`, `fragment:1.8.5`
- **Architecture Components:** `lifecycle-viewmodel:2.8.7`, `lifecycle-livedata:2.8.7`
- **Testing:** `junit:4.13.2`, `androidx.test.ext:junit:1.2.1`, `espresso-core:3.6.1`

## Opening in Android Studio

1. Open Android Studio and choose **Open**.
2. Select the `Cardora` directory (`e:\greatest\Cardora`).
3. Let Gradle sync automatically using the configured Android SDK (`local.properties`).
4. Run the `app` configuration on an emulator or physical device (API 24+).

## Building & Testing from CLI

```powershell
# Using Gradle wrapper (after generating wrapper) or local Gradle 8.11.1
.\gradlew.bat testDebugUnitTest assembleDebug
```

> **Note:** `local.properties` is gitignored and machine-specific. Update `sdk.dir` if moving the project to another machine, or let Android Studio regenerate it on import.

## Architecture Notes

- **UI Layer (`ui/`):** Single-activity host (`MainActivity`) with Fragment screens, XML layouts, and ViewBinding.
- **State Layer (`MainViewModel`):** Holds UI state in `LiveData` and survives configuration changes.
- **Data Layer (`data/`):** `CardRepository` abstracts data access so `InMemoryCardRepository` can later be replaced with Room, SharedPreferences, or a remote API without changing UI code.
- **Theming:** Full Material 3 DayNight support (`values/themes.xml` and `values-night/themes.xml`) with edge-to-edge inset handling.
