# Changelog

All notable changes to **Cardora** (App ID: `237`) are documented in this file.

## [1.0.0] - 2026-12-31

### Added
- Native Android project structure (`com.cardora.app`, Java 17, XML layouts, ViewBinding, Gradle 9.5.0 / AGP 9.0.0, `minSdk 24`, `targetSdk 35`).
- Material Design 3 light & dark themes with Indigo (`#4338CA`), Purple (`#7C3AED`), and Lavender (`#EDE9FE`) palette, typography scale, shapes, and reusable styles.
- 5-tab bottom navigation (`Home`, `Flashcards`, `Quick Quiz`, `Learn`, `Profile`) with state preservation and cross-fade transitions.
- Offline SQLite database (`cardora.db` v4) with 7 tables (`categories`, `flashcards`, `bookmarks`, `quiz_questions`, `scores`, `progress`, `achievements`), foreign-key cascade deletes, and `SafeDbExecutor` error guards.
- 42 detailed cultural flashcards and 42 validated multiple-choice quiz questions across Indian, Japanese, Chinese, African, European, and American cultures.
- Smooth 3D flip animations, bookmark/remove-bookmark toggles, dedicated **Saved** filter, and offline flashcard search with **Clear Filters**.
- Interactive quiz engine (`QuizSession`), instant color-coded feedback, explanations, accuracy calculation, and persistent **Recent Quiz History**.
- Daily Cultural Challenges (Easy / Medium / Hard) with deterministic daily randomization, local reward points, and strict single-completion guards.
- Offline **Learn** Cultural Library with 12 readable articles, country & topic navigation, and an **Article Reader** dialog with **Did You Know?** facts.
- **Profile** screen with live SQLite statistics, overall learning progress bar, and 8 auto-unlocking achievement badges.
- Unified **Global Search** across flashcards, categories, cultural facts, and learning articles.
- Bespoke adaptive launcher icon (with Android 13+ monochrome layer), branded `SplashActivity`, and 6 regional vector emblem illustrations.
- Responsive `values-sw600dp` / `values-land` dimensions and `48dp+` minimum touch targets.

### Fixed
- Fixed Daily Challenge first-launch race condition (`executePendingTransactions` + pending difficulty queue) and rotation state loss (`isDailyChallengeMode`, `answeredCount`).
- Fixed filter chip contrast across all sections using explicit light/dark `ColorStateList` selectors.
- Reduced bottom navigation footer height to a compact `58dp` and added the top-left Cardora logo to the toolbar.
- Replaced non-rendering Mermaid block in `README.md` with a GitHub-safe ASCII architecture flow diagram.
- Marked decorative icons as non-important for TalkBack accessibility.

### Tests
- Added JUnit 4 unit test suites covering schema contracts, seed data, search, quiz scoring, daily challenges, profile stats, achievements, offline resilience, and drawable mappings.
- Added Espresso and SQLite restart-persistence instrumented tests (`CardoraDatabaseTest`, `MainActivityTest`).
