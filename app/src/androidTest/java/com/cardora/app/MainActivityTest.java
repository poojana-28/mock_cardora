package com.cardora.app;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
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
 * Instrumented Espresso UI tests verifying Cardora's Material 3 light theme
 * showcase, sections, and interactive reusable components.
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
    public void showcaseSections_areDisplayed() {
        onView(withId(R.id.welcome_card)).check(matches(isDisplayed()));
        onView(withId(R.id.palette_card)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.typography_card)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.components_card)).perform(scrollTo()).check(matches(isDisplayed()));
    }

    @Test
    public void interactiveComponents_updateAndResetHeroCard() {
        onView(withId(R.id.chip_purple)).perform(scrollTo(), click());
        onView(withId(R.id.preview_input_edit))
                .perform(scrollTo(), replaceText("Lavender Dreams"), closeSoftKeyboard());
        onView(withId(R.id.btn_primary)).perform(scrollTo(), click());

        onView(withId(R.id.card_title)).perform(scrollTo()).check(matches(withText("Lavender Dreams")));
        onView(withId(R.id.card_category)).perform(scrollTo()).check(matches(withText(R.string.chip_purple)));

        onView(withId(R.id.btn_outlined)).perform(scrollTo(), click());
        onView(withId(R.id.card_title)).perform(scrollTo()).check(matches(withText("Welcome to Cardora")));
    }
}
