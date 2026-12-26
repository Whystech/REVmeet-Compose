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
        navArgument(idArg) { type = NavType.LongType }
    )
}

val bottomAppBarDestinations = listOf(Meetings, AddMeeting, About)
val allDestinations: List<AppDestination> =
    listOf(Meetings, AddMeeting, About, MeetingDetails)
