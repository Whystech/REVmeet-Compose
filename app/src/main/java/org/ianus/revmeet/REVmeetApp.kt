package org.ianus.revmeet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import org.ianus.revmeet.models.MeetingModel
import org.ianus.revmeet.navigation.About
import org.ianus.revmeet.navigation.Meetings
import org.ianus.revmeet.navigation.NavHostProvider
import org.ianus.revmeet.navigation.allDestinations
import org.ianus.revmeet.ui.components.general.BottomAppBarProvider
import org.ianus.revmeet.ui.components.general.TopAppBarProvider
import org.ianus.revmeet.ui.theme.REVMeetTheme
import timber.log.Timber
import org.ianus.revmeet.navigation.AddMeeting


// Compose observes additions so the list screen stays in sync.
val meetings = mutableStateListOf<MeetingModel>()

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Timber.plant(Timber.DebugTree())
        Timber.i("REVMeet MainActivity started..")
        setContent {
            REVMeetTheme {
                REVmeetApp()
            }
        }
    }
}

@Composable
fun REVmeetApp(navController: NavHostController = rememberNavController()) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = allDestinations.find { it.route == backStackEntry?.destination?.route }
        ?: Meetings

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBarProvider(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() },
                navigateToAbout = {
                    navController.navigate(About.route) { launchSingleTop = true }
                },
                navigateToAddMeeting = {
                    navController.navigate(AddMeeting.route) { launchSingleTop = true }
                }
            )
        },
        bottomBar = { BottomAppBarProvider(navController, currentScreen) }
    ) { paddingValues ->
        NavHostProvider(
            navController = navController,
            paddingValues = paddingValues,
            meetings = meetings,
            onAddMeeting = ::addMeet
        )
    }
}

fun addMeet(title: String, description: String, typeOfMeet: String) {
    val meeting = MeetingModel()
    meeting.title = title
    meeting.description = description
    meeting.typeOfMeet = typeOfMeet
    meetings.add(meeting)
    Timber.i("Title entered: ${meeting.title}")
    Timber.i("Meetings : $meetings")
}
