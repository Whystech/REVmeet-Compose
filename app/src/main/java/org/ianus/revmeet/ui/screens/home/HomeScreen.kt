package org.ianus.revmeet.ui.screens.home

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import org.ianus.revmeet.navigation.Login
import org.ianus.revmeet.navigation.Meetings
import org.ianus.revmeet.navigation.NavHostProvider
import org.ianus.revmeet.navigation.allDestinations
import org.ianus.revmeet.navigation.bottomAppBarDestinations
import org.ianus.revmeet.navigation.userSignedOutDestinations
import org.ianus.revmeet.ui.components.general.BottomAppBarProvider
import org.ianus.revmeet.ui.components.general.TopAppBarProvider
import org.ianus.revmeet.ui.theme.REVMeetTheme
import org.ianus.revmeet.navigation.About
import org.ianus.revmeet.navigation.AddMeeting
import androidx.compose.runtime.remember
import org.ianus.revmeet.navigation.Register

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(modifier: Modifier = Modifier,
               homeViewModel: HomeViewModel = hiltViewModel(),
               navController: NavHostController = rememberNavController(),
) {
    val currentNavBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = currentNavBackStackEntry?.destination
    val currentBottomScreen =
        allDestinations.find { it.route == currentDestination?.route } ?: Login
    var startScreen = currentBottomScreen

    val currentUser = homeViewModel.currentUser
    val isActiveSession = homeViewModel.isAuthenticated()
    val userEmail = if (isActiveSession) currentUser?.email else ""
    val userName = if (isActiveSession) currentUser?.displayName else ""

        val userDestinations = if (!isActiveSession)
                                    userSignedOutDestinations
                                else bottomAppBarDestinations

      if (isActiveSession) startScreen = Meetings

    Scaffold(
        modifier = modifier,
                  topBar = {
            TopAppBarProvider(
                currentScreen = currentBottomScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() },
                navigateToAbout = {
                    navController.navigate(About.route) { launchSingleTop = true }
                },
                navigateToAddMeeting = {
                    navController.navigate(AddMeeting.route) { launchSingleTop = true }
                },
                email = userEmail.orEmpty(),
                name = userName.orEmpty(),
                showMeetingMenu = isActiveSession
            )
        },
        content = { paddingValues ->
            NavHostProvider(
                modifier = modifier,
                navController = navController,
                startDestination = startScreen,
                paddingValues = paddingValues
            )
        },
        bottomBar = {
            BottomAppBarProvider(
                navController,
                currentScreen = currentBottomScreen,
                userDestinations
            )
        }
    )
}

@Preview(showBackground = true)
@Composable
fun MyAppPreview() {
    REVMeetTheme {
        HomeScreen(modifier = Modifier)
    }
}