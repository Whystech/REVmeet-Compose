package org.ianus.revmeet.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import org.ianus.revmeet.R
import org.ianus.revmeet.ui.components.revmeet.MeetingDetailsText
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import org.ianus.revmeet.ui.components.revmeet.LocationTypeDropdown
import org.ianus.revmeet.ui.components.revmeet.MeetingStartTimePicker
import org.ianus.revmeet.ui.components.revmeet.RadioButtonGroup
import org.ianus.revmeet.ui.components.revmeet.ParticipantLimitSlider
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme

@Composable
fun ScreenMeetingDetails(
    modifier: Modifier = Modifier,
    viewModel: MeetingDetailsViewModel = hiltViewModel()
) {
    val meeting = viewModel.meeting

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(start = 24.dp, end = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        MeetingDetailsText()

        if (viewModel.loadFailed) {
            Text(
                text = stringResource(R.string.meeting_load_error),
                color = MaterialTheme.colorScheme.error
            )
        } else if (viewModel.isLoading) {
            Text(text = stringResource(R.string.loading_meeting))
        } else if (meeting == null) {
            Text(text = stringResource(R.string.meeting_not_found))
        } else {
            var title by rememberSaveable(viewModel.documentId) {
                mutableStateOf(meeting.title)
            }
            var description by rememberSaveable(viewModel.documentId) {
                mutableStateOf(meeting.description)
            }
            var typeOfMeet by rememberSaveable(viewModel.documentId) {
                mutableStateOf(meeting.typeOfMeet)
            }
            var typeOfLocation by rememberSaveable(viewModel.documentId) {
                mutableStateOf(meeting.typeOfLocation)
            }
            var maxNumberOfParticipants by rememberSaveable(viewModel.documentId) {
                mutableStateOf(meeting.maxNumberOfParticipants)
            }
            var startsAt by rememberSaveable(viewModel.documentId) {
                mutableStateOf(meeting.startsAt)
            }
            val titleIsValid = title.isNotEmpty()
            val descriptionIsValid = description.length >= 2
            val hasChanges =
                title != meeting.title ||
                        description != meeting.description ||
                        typeOfMeet != meeting.typeOfMeet ||
                        typeOfLocation != meeting.typeOfLocation ||
                        maxNumberOfParticipants != meeting.maxNumberOfParticipants ||
                        startsAt != meeting.startsAt

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text(text = stringResource(R.string.text_title)) },
                isError = !titleIsValid,
                supportingText = {
                    if (!titleIsValid) {
                        Text(text = stringResource(R.string.error_title_required))
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text(text = stringResource(R.string.text_description)) },
                isError = !descriptionIsValid,
                supportingText = {
                    if (description.isEmpty()) {
                        Text(text = stringResource(R.string.error_description_required))
                    } else if (!descriptionIsValid) {
                        Text(text = stringResource(R.string.error_description_short))
                    }
                },
                modifier = Modifier.fillMaxWidth()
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
                onStartTimeChange = { startsAt = it }
            )
            if (viewModel.saveFailed) {
                Text(
                    text = stringResource(R.string.meeting_save_error),
                    color = MaterialTheme.colorScheme.error
                )
            }
            Button(
                enabled = !viewModel.isSaving && hasChanges && titleIsValid && descriptionIsValid,
                onClick = {
                    viewModel.updateMeeting(
                        meeting.copy(
                            title = title,
                            description = description,
                            typeOfMeet = typeOfMeet,
                            typeOfLocation = typeOfLocation,
                            maxNumberOfParticipants = maxNumberOfParticipants,
                            startsAt = startsAt
                        )
                    )
                }
            ) {
                Text(text = stringResource(R.string.action_save))
            }
        }
    }
}