package com.example.hotel;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.containsString;

@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void headerAndStatsVisible() {
        onView(withId(R.id.tvHeaderTitle)).check(matches(withText(containsString("Citrus Hotel"))));
        onView(withId(R.id.tvCountFree)).check(matches(isDisplayed()));
        onView(withId(R.id.tvCountBooked)).check(matches(isDisplayed()));
        onView(withId(R.id.tvCountOccupied)).check(matches(isDisplayed()));
    }

    @Test
    public void filterOccupiedWorksWithoutCrash() {
        onView(withId(R.id.btnFilterFree)).perform(click());
        onView(withId(R.id.tvActiveFilter)).check(matches(withText(containsString("Свободные"))));

        onView(withId(R.id.btnFilterBooked)).perform(click());
        onView(withId(R.id.tvActiveFilter)).check(matches(withText(containsString("В броне"))));

        onView(withId(R.id.btnFilterOccupied)).perform(click());
        onView(withId(R.id.tvActiveFilter)).check(matches(withText(containsString("Гости сейчас"))));
    }
}
