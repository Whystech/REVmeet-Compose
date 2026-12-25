package org.ianus.revmeet.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.ianus.revmeet.models.MeetingModel
import org.ianus.revmeet.ui.screens.AddMeet
import org.ianus.revmeet.ui.screens.ScreenAbout
import org.ianus.revmeet.ui.screens.ScreenMeetingList

@Composable
fun NavHostProvider(
    navController: NavHostController,
    paddingValues: PaddingValues,
    meetings: List<MeetingModel>,
    onAddMeeting: (String, String, String) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Meetings.route,
        modifier = Modifier.padding(paddingValues)
    ) {
        composable(Meetings.route) { ScreenMeetingList(meetings = meetings) }
        composable(AddMeeting.route) { AddMeet(onAddMeeting = onAddMeeting) }
        composable(About.route) { ScreenAbout() }
    }
}
