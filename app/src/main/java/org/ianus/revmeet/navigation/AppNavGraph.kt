package org.ianus.revmeet.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.ianus.revmeet.ui.screens.AddMeet
import org.ianus.revmeet.ui.screens.ScreenAbout
import org.ianus.revmeet.ui.screens.ScreenMeetingList
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import org.ianus.revmeet.ui.screens.AddMeetingViewModel
import org.ianus.revmeet.ui.screens.MeetingListViewModel
import org.ianus.revmeet.ui.screens.ScreenMeetingDetails

@Composable
fun NavHostProvider(
    navController: NavHostController,
    paddingValues: PaddingValues,
) {
    val addMeetingViewModel: AddMeetingViewModel = hiltViewModel()
    NavHost(
        navController = navController,
        startDestination = Meetings.route,
        modifier = Modifier.padding(paddingValues)
    ) {
        composable(Meetings.route) {
            val viewModel: MeetingListViewModel = hiltViewModel()
            val savedMeetings by viewModel.meetings.collectAsState()
            ScreenMeetingList(
                meetings = savedMeetings,
                onDeleteMeeting = viewModel::deleteMeeting,
                onOpenMeeting = { meetingId ->
                    navController.navigateToMeetingDetails(meetingId)
                }
            )
        }

        composable(AddMeeting.route) {
            AddMeet(onAddMeeting = addMeetingViewModel::addMeeting)

        }
        composable(About.route) { ScreenAbout() }

        /// Point to the meeting details composable
        composable(
            route = MeetingDetails.route,
            arguments = MeetingDetails.arguments
        ) {
            ScreenMeetingDetails()
        }
    }
}
private fun NavHostController.navigateToMeetingDetails(meetingId: Long) {
    navigate("meeting_details/$meetingId")
}
