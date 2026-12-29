package org.ianus.revmeet.navigation

import android.net.Uri
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.ianus.revmeet.ui.screens.AddMeet
import org.ianus.revmeet.ui.screens.ScreenAbout
import org.ianus.revmeet.ui.screens.ScreenAllMeetings
import org.ianus.revmeet.ui.screens.ScreenMeetingList
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import org.ianus.revmeet.ui.screens.AddMeetingViewModel
import org.ianus.revmeet.ui.screens.MeetingListViewModel
import org.ianus.revmeet.ui.screens.ScreenMeetingDetails
import org.ianus.revmeet.ui.screens.home.HomeScreen
import org.ianus.revmeet.ui.screens.login.LoginScreen
import org.ianus.revmeet.ui.screens.profile.ProfileScreen
import org.ianus.revmeet.ui.screens.register.RegisterScreen

@Composable
fun NavHostProvider(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    startDestination: AppDestination = Meetings,
    paddingValues: PaddingValues,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination.route,
        modifier = modifier.padding(paddingValues)
    ) {
        composable(Meetings.route) {
            val viewModel: MeetingListViewModel = hiltViewModel()
            val savedMeetings by viewModel.meetings.collectAsState()
            ScreenMeetingList(
                meetings = savedMeetings,
                loadFailed = viewModel.loadFailed,
                deleteFailed = viewModel.deleteFailed,
                onDeleteMeeting = viewModel::deleteMeeting,
                onOpenMeeting = { meetingId ->
                    navController.navigateToMeetingDetails(meetingId)
                }
            )
        }

        composable(AllMeetings.route) {
            ScreenAllMeetings()
        }

        composable(AddMeeting.route) {
            val viewModel: AddMeetingViewModel = hiltViewModel()
            AddMeet(
                onAddMeeting = viewModel::addMeeting,
                isSaving = viewModel.isSaving,
                saveFailed = viewModel.saveFailed
            )

        }
                composable(About.route) { ScreenAbout() }

        composable(Home.route) {
            HomeScreen(modifier = modifier)
        }

        composable(Login.route) {
            LoginScreen(navController = navController)
        }

        composable(Register.route) {
            RegisterScreen(navController = navController)
        }

        composable(Profile.route) {
            ProfileScreen(
                onSignOut = {
                    navController.navigate(Login.route) {
                        popUpTo(navController.graph.id) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }

        /// Point to the meeting details composable
        composable(
            route = MeetingDetails.route,
            arguments = MeetingDetails.arguments
        ) {
            ScreenMeetingDetails()
        }
    }
}
private fun NavHostController.navigateToMeetingDetails(meetingId: String) {
    navigate("meeting_details/${Uri.encode(meetingId)}")
}
