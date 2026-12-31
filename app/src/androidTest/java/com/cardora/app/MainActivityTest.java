package com.cardora.app;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isChecked;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.junit.Assert.assertEquals;

import android.content.Context;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.cardora.app.ui.main.MainActivity;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Instrumented Espresso UI tests verifying bottom navigation between Home,
 * Flashcards, Quick, Learn, and Profile with state preservation.
 */
@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void useAppContext_hasCardoraPackage() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("com.cardora.app.debug", appContext.getPackageName());
    }

    @Test
    public void bottomNavigation_switchesAcrossAllFiveTabs() {
        onView(withId(R.id.welcome_card)).check(matches(isDisplayed()));

        onView(withId(R.id.nav_flashcards)).perform(click());
        onView(withId(R.id.flashcards_heading)).check(matches(isDisplayed()));

        onView(withId(R.id.nav_quick)).perform(click());
        onView(withId(R.id.quick_heading)).check(matches(isDisplayed()));

        onView(withId(R.id.nav_learn)).perform(click());
        onView(withId(R.id.learn_heading)).check(matches(isDisplayed()));

        onView(withId(R.id.nav_profile)).perform(click());
        onView(withId(R.id.profile_name)).check(matches(isDisplayed()));
        onView(withId(R.id.profile_progress_card)).check(matches(isDisplayed()));
        onView(withId(R.id.profile_stats_row_1)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.profile_stats_row_2)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.profile_stats_row_3)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.profile_achievements_recycler)).perform(scrollTo()).check(matches(isDisplayed()));

        onView(withId(R.id.nav_home)).perform(click());
        onView(withId(R.id.welcome_card)).check(matches(isDisplayed()));
    }

    @Test
    public void quizTab_displaysFourOptionsFeedbackAndAdvances() {
        onView(withId(R.id.nav_quick)).perform(click());
        onView(withId(R.id.quiz_question_card)).check(matches(isDisplayed()));
        onView(withId(R.id.quiz_option_a)).check(matches(isDisplayed()));
        onView(withId(R.id.quiz_option_b)).check(matches(isDisplayed()));
        onView(withId(R.id.quiz_option_c)).check(matches(isDisplayed()));
        onView(withId(R.id.quiz_option_d)).check(matches(isDisplayed()));

        // Select an answer and verify instant feedback + explanation appear
        onView(withId(R.id.quiz_option_b)).perform(scrollTo(), click());
        onView(withId(R.id.quiz_feedback_card)).check(matches(isDisplayed()));
        onView(withId(R.id.btn_quiz_next)).perform(scrollTo(), click());
        onView(withId(R.id.quiz_question_number)).check(matches(withText("Question 2 of 42")));
    }

    @Test
    public void homeDashboard_displaysAllSectionsAndShortcutsWork() {
        onView(withId(R.id.welcome_card)).check(matches(isDisplayed()));
        onView(withId(R.id.stats_row)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.daily_challenges_row)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.shortcuts_grid)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.categories_recycler)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.featured_recycler)).perform(scrollTo()).check(matches(isDisplayed()));

        // Shortcut jumps straight to Quick Add tab
        onView(withId(R.id.shortcut_quick)).perform(scrollTo(), click());
        onView(withId(R.id.quick_heading)).check(matches(isDisplayed()));

        // Navigate back Home and test Daily Fact CTA
        onView(withId(R.id.nav_home)).perform(click());
        onView(withId(R.id.btn_study_daily)).perform(scrollTo(), click());
        onView(withId(R.id.learn_heading)).check(matches(isDisplayed()));
    }

    @Test
    public void dailyChallenge_launchesImmediatelyFromHome() {
        onView(withId(R.id.btn_challenge_easy)).perform(scrollTo(), click());
        onView(withId(R.id.quiz_question_card)).check(matches(isDisplayed()));
        onView(withId(R.id.quiz_question_number)).check(matches(withText("Question 1 of 3")));
    }

    @Test
    public void flashcards_supportsCategoryFlipPrevNextAndBookmark() {
        onView(withId(R.id.nav_flashcards)).perform(click());
        onView(withId(R.id.filter_indian)).perform(click()).check(matches(isChecked()));
        onView(withId(R.id.flashcard_side_badge)).check(matches(withText(R.string.learn_side_question)));

        // Flip card to show Answer & Explanation
        onView(withId(R.id.btn_flashcard_flip)).perform(scrollTo(), click());
        onView(withId(R.id.flashcard_side_badge)).check(matches(withText(R.string.learn_side_answer)));
        onView(withId(R.id.flashcard_explanation_text)).check(matches(isDisplayed()));

        // Toggle bookmark
        onView(withId(R.id.btn_bookmark_card)).perform(scrollTo(), click());

        // Navigate Next and Previous
        onView(withId(R.id.btn_flashcard_next)).perform(scrollTo(), click());
        onView(withId(R.id.flashcards_position_text)).check(matches(withText("2 of 8")));
        onView(withId(R.id.btn_flashcard_prev)).perform(scrollTo(), click());
        onView(withId(R.id.flashcards_position_text)).check(matches(withText("1 of 8")));

        // Verify Saved filter displays the bookmarked card
        onView(withId(R.id.filter_saved)).perform(click()).check(matches(isChecked()));
        onView(withId(R.id.flashcard_viewer_card)).check(matches(isDisplayed()));
    }

    @Test
    public void flashcards_searchEmptyStateAndClearFilters() {
        onView(withId(R.id.nav_flashcards)).perform(click());
        onView(withId(R.id.flashcards_search_input))
                .perform(replaceText("xyznonexistent"), closeSoftKeyboard());
        onView(withId(R.id.flashcards_empty_container)).check(matches(isDisplayed()));

        onView(withId(R.id.btn_clear_filters)).perform(click());
        onView(withId(R.id.flashcard_viewer_card)).check(matches(isDisplayed()));
        onView(withId(R.id.filter_all)).check(matches(isChecked()));
    }

    @Test
    public void learnSection_filtersByCountryAndTopicAndPreservesTab() {
        onView(withId(R.id.nav_learn)).perform(click());
        onView(withId(R.id.learn_heading)).check(matches(isDisplayed()));
        onView(withId(R.id.learn_country_japanese)).perform(click()).check(matches(isChecked()));
        onView(withId(R.id.learn_topic_art)).perform(click()).check(matches(isChecked()));
        onView(withId(R.id.learn_articles_recycler)).check(matches(isDisplayed()));

        activityRule.getScenario().recreate();

        onView(withId(R.id.learn_heading)).check(matches(isDisplayed()));
        onView(withId(R.id.learn_country_japanese)).check(matches(isChecked()));
    }
}
