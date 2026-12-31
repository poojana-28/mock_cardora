# Cardora

A polished, **100% offline** native Android cultural learning application built with **Java**, **XML layouts**, **Material Design 3**, **ViewBinding**, **SQLite**, and **Gradle**.

## App Identity

| Setting | Value |
|---|---|
| **App Name** | Cardora |
| **Application ID / Namespace** | `com.cardora.app` (debug: `com.cardora.app.debug`) |
| **Version** | `1.0.0` (`versionCode = 1`) |
| **Minimum SDK** | API 24 (Android 7.0 Nougat) |
| **Target / Compile SDK** | API 35 (Android 15) |
| **Java Compatibility** | Java 17 |
| **Gradle / AGP** | Gradle 9.5.0 / Android Gradle Plugin 9.0.0 |
| **Offline Mode** | Zero network permissions (`AndroidManifest.xml`) |

## Key Features

- **Material Design 3 Theme:** Indigo (`#4338CA`), Purple (`#7C3AED`), and Lavender (`#EDE9FE`) light palette with synced dark theme, custom typography scale, shape system, and reusable component styles.
- **5-Tab Bottom Navigation with State Preservation:**
  - **Home** — Daily Cultural Fact hero card, live SQLite learning stats, **Daily Cultural Challenges** (Easy/Medium/Hard with points & single-completion guards), quick shortcuts, 6-region category grid with bespoke vector emblems, and featured cards.
  - **Flashcards** — 42 curated cultural flashcards (Indian, Japanese, Chinese, African, European, American) with search bar, regional + **Saved** filters, smooth 3D `rotationY` flip animations, Previous/Next navigation, live bookmark toggles, and **Clear Filters** empty state.
  - **Quick Quiz** — 42 validated multiple-choice cultural quiz questions (Easy/Medium/Hard), 4 options with green/red feedback & explanations, `QuizSession` validation engine, overall accuracy, and persistent **Recent Quiz History**.
  - **Learn** — Offline Cultural Library of 12 readable articles organized by **country** and **topic** with a distraction-free **Article Reader** dialog and **Did You Know?** fact callouts.
  - **Profile** — Live SQLite statistics (Studied Cards, Quizzes Done, Correct, Incorrect, Accuracy, Bookmarks), overall progress bar, Daily Challenge points, and 8 auto-unlocking **Achievement** badges.
- **Global Search:** Accessible from the toolbar on every tab — searches flashcards, categories, cultural facts, and learning articles with direct screen navigation.
- **Responsive & Accessible:** `values-sw600dp` and `values-land` dimension overrides, `48dp` minimum touch targets, scrollable containers (`NestedScrollView`), and `SafeDbExecutor` SQLite error guards.

## Verification

```powershell
.\gradlew.bat testDebugUnitTest compileDebugAndroidTestJavaWithJavac assembleDebug --offline --no-daemon
```

- **Local Unit Tests:** 36 passed across 14 test classes
- **Instrumented Tests:** `CardoraDatabaseTest` (incl. restart persistence across v4 schema) & `MainActivityTest` (Espresso UI flows)
- **Database:** `cardora.db` v4 (7 tables: `categories`, `flashcards`, `bookmarks`, `quiz_questions`, `scores`, `progress`, `achievements`)
