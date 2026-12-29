package org.ianus.revmeet.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.ianus.revmeet.R
import org.ianus.revmeet.ui.theme.REVMeetTheme
import org.ianus.revmeet.ui.components.revmeet.LocationTypeDropdown
import org.ianus.revmeet.ui.components.revmeet.MeetingStartTimePicker
import org.ianus.revmeet.ui.components.revmeet.RadioButtonGroup
import org.ianus.revmeet.ui.components.revmeet.CreateText
import org.ianus.revmeet.ui.components.revmeet.ParticipantLimitSlider

// Customized error handling to be able to trigger errors for both title and description.
@Composable
fun AddMeet(
    modifier: Modifier = Modifier,
    onAddMeeting: (String, String, String, String, Int, Long) -> Unit,
    isSaving: Boolean = false,
    saveFailed: Boolean = false
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf ("")}
    var showTitleError by remember { mutableStateOf(false) }
    var showDescriptionError by remember { mutableStateOf(false) }
    var showStartTimeError by remember { mutableStateOf(false) }
    var typeOfMeet by remember { mutableStateOf ("Static")}
    val defaultLocationType = stringResource(R.string.location_parking_lot)
    var typeOfLocation by remember { mutableStateOf(defaultLocationType) }
    var maxNumberOfParticipants by remember { mutableIntStateOf(2) }
    var startsAt by remember { mutableStateOf(0L) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(all = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        CreateText()
        OutlinedTextField(
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.primary,
                cursorColor = MaterialTheme.colorScheme.primary
            ),
            value = title,
            onValueChange = {
                title = it
                showTitleError = false
            },
            isError = showTitleError,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(id = R.string.text_title_hint)) },
            trailingIcon = {
                if (showTitleError)
                    Icon(
                        Icons.Filled.Warning, "error",
                        tint = MaterialTheme.colorScheme.error
                    )
                else
                    Icon(
                        Icons.Default.Edit, contentDescription = "add/edit",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
            } ,
            supportingText = { ShowSupportText(showTitleError) }
        )
        OutlinedTextField(
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.primary,
                cursorColor = MaterialTheme.colorScheme.primary
            ),
            value = description,
            onValueChange = {
                description = it
                showDescriptionError = false
            },
            isError = showDescriptionError,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(id = R.string.text_description_hint)) },
            trailingIcon = {
                if (showDescriptionError)
                    Icon(
                        Icons.Filled.Warning, "error",
                        tint = MaterialTheme.colorScheme.error
                    )
                else
                    Icon(
                        Icons.Default.Edit, contentDescription = "add/edit",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
            } ,
            supportingText = { ShowSupportText(showDescriptionError) }
        )

        RadioButtonGroup(
            selectedType = typeOfMeet,
            onMeetTypeChange = { selectedType ->
                typeOfMeet = selectedType
            }
        )
        Text(
            text = "Type of Location",
            style = MaterialTheme.typography.titleSmall
        )
        LocationTypeDropdown(
            selectedType = typeOfLocation,
            onLocationTypeChange = { selectedType ->
                typeOfLocation = selectedType
            }
        )
        ParticipantLimitSlider(
            limit = maxNumberOfParticipants,
            onLimitChange = { maxNumberOfParticipants = it }
        )
        MeetingStartTimePicker(
            startsAt = startsAt,
            onStartTimeChange = {
                startsAt = it
                showStartTimeError = false
            }
        )
        if (showStartTimeError) {
            Text(
                text = stringResource(R.string.start_time_required),
                color = MaterialTheme.colorScheme.error
            )
        }

        if (saveFailed) {
            Text(
                text = stringResource(R.string.meeting_save_error),
                color = MaterialTheme.colorScheme.error
            )
        }
        Button(
            enabled = !isSaving,
            onClick = {
                if (title.isEmpty())  {
                    showTitleError = true
                }
                else if (description.isEmpty()) {
                    showDescriptionError = true
                }
                else if (startsAt == 0L) {
                    showStartTimeError = true
                }
                else {
                    onAddMeeting(title, description, typeOfMeet, typeOfLocation, maxNumberOfParticipants, startsAt)
                }
            },
            modifier = Modifier.align(Alignment.CenterHorizontally),
            elevation = ButtonDefaults.buttonElevation(20.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add")
            Spacer(modifier = Modifier.width(width = 4.dp))
            Text(stringResource(id = R.string.button_add_meet))
        }
    }
}



@Composable
fun ShowSupportText(isError: Boolean) {
    if (isError)
            Text(
                text = "This Field is Required",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.error,
            )
        else Text(text = "")
    }

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun AddMeetPreview() {
    REVMeetTheme() {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(id = R.string.app_name),
                            color = Color.White
                        )
                    },
                    colors = TopAppBarDefaults.largeTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    navigationIcon = {
                        Icon(imageVector = Icons.Filled.Menu,
                            contentDescription = "Menu",
                            tint = Color.White)
                    }
                )
            },

            )
        { innerPadding ->
            AddMeet(
                modifier = Modifier.padding(innerPadding),
                onAddMeeting = { _, _, _, _, _, _ -> }
            )
        }
    }
}
