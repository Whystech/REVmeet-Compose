package org.ianus.revmeet.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.ui.graphics.vector.ImageVector
import org.ianus.revmeet.R
import androidx.compose.material.icons.filled.Details
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person

interface AppDestination {
    val route: String
    @get:StringRes val label: Int
    val icon: ImageVector
}

object Meetings : AppDestination {
    override val route = "meetings"
    override val label = R.string.nav_meetings
    override val icon = Icons.AutoMirrored.Filled.List
}

object AllMeetings : AppDestination {
    override val route = "all_meetings"
    override val label = R.string.nav_all_meetings
    override val icon = Icons.Filled.Groups
}

object AddMeeting : AppDestination {
    override val route = "add_meeting"
    override val label = R.string.nav_add_meeting
    override val icon = Icons.Filled.Add
}

object About : AppDestination {
    override val route = "about"
    override val label = R.string.nav_about
    override val icon = Icons.Filled.Info
}

object MeetingDetails : AppDestination {
    override val icon = Icons.Filled.Details
    override val label = R.string.meeting_details_title
    const val idArg = "id"
    override val route = "meeting_details/{$idArg}"
    val arguments = listOf(
        navArgument(idArg) { type = NavType.StringType }
    )
}

object Home : AppDestination {
    override val route = "home"
    override val label = R.string.app_name
    override val icon = Icons.Filled.Home
}

object Profile : AppDestination {
    override val route = "profile"
    override val label = R.string.nav_profile
    override val icon = Icons.Filled.Person
}

object Login : AppDestination {
    override val route = "login"
    override val label = R.string.login
    override val icon = Icons.AutoMirrored.Filled.Login
}

object Register : AppDestination {
    override val route = "register"
    override val label = R.string.register
    override val icon = Icons.Filled.AccountCircle
}

val bottomAppBarDestinations = listOf(AddMeeting, Meetings, AllMeetings, About, Profile)
val userSignedOutDestinations = listOf(Login, Register)
val allDestinations: List<AppDestination> =
    listOf(Meetings, AllMeetings, AddMeeting, About, MeetingDetails, Home, Profile, Login, Register)
