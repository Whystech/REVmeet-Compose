package org.ianus.revmeet.ui.components.general

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import org.ianus.revmeet.R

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