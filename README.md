# Cardora

> **Explore World Cultures Offline** — A polished, 100% offline native Android learning app built with Java, XML layouts, Material Design 3, and SQLite.

| Property | Value |
|---|---|
| **App Name** | Cardora |
| **App ID** | `237` |
| **Application Package ID** | `com.cardora.app` (debug: `com.cardora.app.debug`) |
| **Version** | `1.0.0` (`versionCode = 1`) |
| **Minimum SDK** | API 24 (Android 7.0 Nougat) |
| **Target / Compile SDK** | API 35 (Android 15) |
| **Offline Status** | 100% Offline (zero network permissions) |
| **Debug APK** | `app/build/outputs/apk/debug/app-debug.apk` (`6,573,663` bytes / ~6.27 MB) |

---

## Description

**Cardora** makes discovering global cultures engaging, structured, and accessible anywhere—even without an internet connection. Using an indigo, purple, and lavender **Material Design 3** light theme (with a synced dark theme), Cardora brings together flashcards, interactive multiple-choice quizzes, daily challenges, readable cultural articles, bookmarking, global search, progress analytics, and achievement badges inside a single responsive Android app.

Every card, quiz question, article, vector illustration, bookmark, score, achievement, and challenge reward is stored **locally on the device** using **SQLite (`cardora.db` v4)** and **SharedPreferences**, ensuring instant responsiveness and reliable persistence across app restarts.

---

## Features

- **Branded Launch Experience**
  - Adaptive launcher icon with linear indigo-to-purple gradient, layered flashcard emblem, golden cultural sparkle, and Android 13+ monochrome layer.
  - Full-bleed `SplashActivity` with smooth entrance animation transitioning cleanly to `MainActivity`.
- **Home Dashboard (`Home`)**
  - **Daily Cultural Fact** hero card with regional gradient, vector icon, explanation, and **Study Now** CTA.
  - Live SQLite **Learning Statistics** (Total Cards, Reviewed, Unlocked Badges).
  - **Daily Cultural Challenges** (`Easy +50`, `Medium +100`, `Hard +175`) with deterministic daily randomization, local reward points, and strict single-completion guards.
  - Quick navigation shortcuts and a **2-column Explore Categories** grid featuring 6 bespoke regional vector emblems (**Indian, Japanese, Chinese, African, European, American**).
  - **Featured Cards** previewing diverse cultures.
- **Interactive Flashcards (`Flashcards`)**
  - **42 detailed cultural flashcards** across Indian (8), Japanese (7), Chinese (7), African (7), European (7), and American (6) cultures covering festivals, food, clothing, art, and heritage.
  - Smooth **3D `rotationY` flip animations** revealing Question, Answer, and rich Explanation.
  - Live **Search** (questions, answers, explanations, categories), regional chips, dedicated **Saved** filter, and **Clear Filters** empty state.
  - **Previous / Next** navigation with slide transitions, linear progress indicator, jump-to-card list, and **Bookmark / Remove-Bookmark** toggles synced to SQLite.
- **Interactive Cultural Quiz (`Quick Quiz`)**
  - **42 validated multiple-choice quiz questions** across **Easy, Medium, and Hard** difficulties, each with 4 distinct options and detailed explanations.
  - Color-coded instant feedback (green correct / red incorrect), locked re-answering, progress indicator, and `QuizSession` validation engine.
  - Results summary with **Overall Accuracy** and persistent **Recent Quiz History** stored in SQLite.
- **Cultural Library (`Learn`)**
  - **12 readable offline articles** organized by **country/region** and **topic** (`Festivals`, `Food`, `Clothing`, `Art`, `Heritage`).
  - Distraction-free **Article Reader** dialog with generous typography and highlighted **Did You Know?** fact callouts.
- **Profile, Progress & Achievements (`Profile`)**
  - Live **Overall Learning Progress** bar (`X of 42 cards studied`).
  - 2×3 SQLite stats grid: **Studied Cards, Quizzes Done, Correct, Incorrect, Accuracy, Bookmarks**.
  - **8 automatic Achievement Badges** (*First Review, Dedicated Learner, Culture Scholar, World Explorer, Curator, Master Collector, Quiz Starter, Challenge Champion*) unlocked from actual progress.
- **Global Search**
  - Accessible from the toolbar search icon on **every tab**.
  - Searches **flashcards, categories, cultural facts, and learning articles** from one interface with direct navigation to the matching screen.
- **Responsive & Accessible UI**
  - `values-sw600dp` tablet and `values-land` landscape dimension overrides.
  - `48dp+` minimum touch targets across interactive controls, `NestedScrollView` layouts, high-contrast palettes, and smooth fade transitions.

---

## Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 17 |
| **UI & Layouts** | XML Layouts, ViewBinding, Material Design 3, ConstraintLayout, RecyclerView, CardView |
| **Architecture** | Single-Activity (`MainActivity`) + 5 Tagged Fragments + Shared `MainViewModel` (`LiveData`) + Repository Pattern |
| **Local Database** | Native Android SQLite (`SQLiteOpenHelper`, `cardora.db` v4, 7 tables with foreign-key cascades) |
| **Local Preferences** | `SharedPreferences` (Daily Cultural Challenge points & completion flags) |
| **Visual Assets** | Optimized offline Android Vector Drawables (`<vector>`) & gradient `<shape>` drawables |
| **Error Handling** | `SafeDbExecutor` guarding SQLite queries against transient errors |
| **Build System** | Gradle 9.5.0, Android Gradle Plugin 9.0.0, Version Catalog (`gradle/libs.versions.toml`) |
| **Testing** | JUnit 4 (36 unit tests across 14 classes) + Espresso & AndroidJUnit4 instrumented tests |

---

## Tech Flow

```mermaid
flowchart TD
    Launch["Launcher Icon (Adaptive + Monochrome)"] --> Splash["SplashActivity (Branded Gradient)"]
    Splash --> Main["MainActivity (Toolbar + Global Search + Bottom Nav)"]

    Main --> Home["HomeFragment (Dashboard & Daily Challenges)"]
    Main --> Flash["FlashcardsFragment (42 Cards, Search, 3D Flip, Saved)"]
    Main --> Quiz["QuickFragment (42 Quiz Qs, Scoring, History)"]
    Main --> Learn["LearnFragment (12 Offline Articles & Reader)"]
    Main --> Profile["ProfileFragment (Stats, Progress, 8 Badges)"]

    Home --> VM["MainViewModel (LiveData + State Preservation)"]
    Flash --> VM
    Quiz --> VM
    Learn --> Articles["CulturalArticlesData (Offline Library)"]
    Profile --> VM
    Main --> GlobalSearch["GlobalSearchEngine (Unified Offline Search)"]

    VM --> Repos["SQLite Repositories + DailyChallengeManager"]
    GlobalSearch --> Repos
    GlobalSearch --> Articles

    Repos --> Safe["SafeDbExecutor (Graceful Error Handling)"]
    Safe --> DB[("cardora.db (SQLite v4)")]
    Repos --> Prefs[("SharedPreferences (Daily Points & Flags)")]
```

**SQLite Tables (`cardora.db` v4):** `categories`, `flashcards`, `bookmarks` (FK cascade delete), `quiz_questions`, `scores`, `progress`, `achievements`.

---

## End Users

- **Students & Exam Prep Learners** seeking quick, offline cultural knowledge flashcards and self-testing quizzes.
- **Travelers & Culture Enthusiasts** exploring global festivals, cuisines, traditional clothing, arts, and heritage landmarks without needing Wi-Fi or mobile data.
- **Educators & Parents** sharing structured, bite-sized cultural articles and interesting facts in a distraction-free environment.
- **Daily Habit Builders** motivated by randomized Daily Cultural Challenges, accuracy tracking, and achievement milestones.

---

## Installation Process

### Option 1: Install the Prebuilt Debug APK (via `adb`)
1. Connect an Android device (API 24+, USB debugging enabled) or start an Android emulator.
2. Install and launch the APK:
   ```powershell
   adb install -r app\build\outputs\apk\debug\app-debug.apk
   adb shell am start -n com.cardora.app.debug/com.cardora.app.ui.splash.SplashActivity
   ```

### Option 2: Open & Run in Android Studio
1. Open **Android Studio** → **File → Open**.
2. Select the `Cardora` directory.
3. Wait for Gradle sync to complete (`local.properties` points to your local Android SDK).
4. Select an emulator or connected device (API 24+) and click **Run** (`Shift + F10`).

### Option 3: Build from Command Line
```powershell
.\gradlew.bat clean testDebugUnitTest assembleDebug --offline --no-daemon
```
The output APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

---

## Important Notes

- **100% Offline Guarantee:** `AndroidManifest.xml` declares **no** `INTERNET` or `ACCESS_NETWORK_STATE` permissions. All data, quizzes, articles, and illustrations work completely offline.
- **Non-Destructive Database Upgrades:** `CardoraDbHelper` migrates `cardora.db` from `v1 → v2 → v3 → v4` using safe `ALTER TABLE` statements and `CONFLICT_IGNORE` seeding so user bookmarks, scores, progress, and custom cards are preserved.
- **Local Configuration:** `local.properties` is gitignored and machine-specific; update `sdk.dir` if moving the project to another machine.
- **JDK Compatibility:** Configured for **Gradle 9.5.0 / AGP 9.0.0** (compatible with JDK 24 and Android Studio). Java source/target compatibility is `VERSION_17`.
- **On-Device Instrumented Tests:** Local unit tests (`36 passed, 0 failed`) run cleanly offline via `testDebugUnitTest`. Instrumented Espresso and SQLite restart tests (`CardoraDatabaseTest`, `MainActivityTest`) compile cleanly and can be executed on a connected device/emulator with `.\gradlew.bat connectedDebugAndroidTest`.
- **APK Verification:** Latest clean debug APK verified via `aapt dump badging` (`com.cardora.app.debug`, `versionCode=1`, `versionName=1.0.0-debug`, `minSdk=24`, `targetSdk=35`, `label=Cardora`, launcher `SplashActivity`) — SHA-256: `44607E9F1AD8EB3C383DFFB44F4FCAEAB228CD1DF56D0375D49F3A6576C7523C`.
