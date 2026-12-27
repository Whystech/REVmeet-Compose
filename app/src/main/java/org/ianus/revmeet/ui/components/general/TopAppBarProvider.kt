package org.ianus.revmeet.ui.components.general

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import org.ianus.revmeet.R
import org.ianus.revmeet.navigation.AppDestination
import org.ianus.revmeet.ui.theme.ActuateFontFamily
import androidx.compose.foundation.layout.Column

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarProvider(
    currentScreen: AppDestination,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
        navigateToAbout: () -> Unit,
    navigateToAddMeeting: () -> Unit,
    email: String = "",
    name: String = "",
    showMeetingMenu: Boolean = true
) {
    TopAppBar(
        title = {
            Column {
                Text(
                    text = stringResource(currentScreen.label),
                    fontFamily = ActuateFontFamily
                )
               // if (name.isNotEmpty()) Text(name)
               // if (email.isNotEmpty()) Text(email)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.navigate_back))
                }
            }
        },
          actions = {
            if (showMeetingMenu) AppDropdownMenu(navigateToAbout, navigateToAddMeeting)
        }
    )
}

@Composable
fun AppDropdownMenu(navigateToAbout: () -> Unit, navigateToAddMeeting: () -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(Icons.Filled.MoreVert, contentDescription = stringResource(R.string.more_options))
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = { Text(stringResource(R.string.menu_about)) },
                onClick = {
                    expanded = false
                    navigateToAbout()
                }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.menu_add_meeting)) },
                onClick = {
                    expanded = false
                    navigateToAddMeeting()

                }
            )
        }

    }
}
