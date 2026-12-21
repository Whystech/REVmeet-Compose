package org.ianus.revmeet

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class MeetingScreensTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun clearMeetings() {
        composeRule.runOnIdle { meetings.clear() }
    }

    @Test
    fun addedMeetingAppearsWhenSwitchingScreens() {
        composeRule.onNodeWithContentDescription("View meetings").performClick()
        composeRule.onNodeWithContentDescription("Add meeting").performClick()

        composeRule.onNodeWithText("Enter Title").performTextInput("Weekend meet")
        composeRule.onNodeWithText("Enter Description").performTextInput("At the park")
        composeRule.onNodeWithText("Add Meet").performClick()
        composeRule.onNodeWithContentDescription("View meetings").performClick()

        composeRule.onNodeWithText("Weekend meet").assertExists()
        composeRule.onNodeWithText("At the park").assertExists()
        composeRule.onNodeWithText("Static").assertExists()
    }
}
