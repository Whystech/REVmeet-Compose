package org.ianus.revmeet

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class NavigationTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun clearMeetings() {
        composeRule.runOnUiThread { meetings.clear() }
    }

    @Test
    fun addingMeetingAndNavigatingBackShowsItInList() {
        composeRule.onNode(hasText("Add meeting") and hasClickAction()).performClick()
        composeRule.onNodeWithText("Enter Title").performTextInput("Weekend meet")
        composeRule.onNodeWithText("Enter Description").performTextInput("At the park")
        composeRule.onNodeWithText("Add Meet").performScrollTo().performClick()

        composeRule.onNodeWithContentDescription("Back").performClick()
        composeRule.onNodeWithText("Weekend meet").assertIsDisplayed()
        composeRule.onNodeWithText("At the park").assertIsDisplayed()
    }

    @Test
    fun aboutCanBeOpenedFromBottomBarAndMenu() {
        composeRule.onNode(hasText("About") and hasClickAction()).performClick()
        composeRule.onNodeWithText("REVmeet helps you create and view car meetings.")
            .assertIsDisplayed()

        composeRule.onNodeWithContentDescription("Back").performClick()
        composeRule.onNodeWithContentDescription("More options").performClick()
        composeRule.onNodeWithText("About REVmeet").performClick()
        composeRule.onNodeWithText("REVmeet helps you create and view car meetings.")
            .assertIsDisplayed()
    }
}
