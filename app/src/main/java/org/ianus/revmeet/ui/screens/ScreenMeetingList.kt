package org.ianus.revmeet.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.ianus.revmeet.models.MeetingModel
import org.ianus.revmeet.firebase.services.FirestoreMeeting
import org.ianus.revmeet.ui.theme.REVMeetTheme
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import org.ianus.revmeet.R
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme

@Composable
fun ScreenMeetingList(
    meetings: List<FirestoreMeeting>,
    onDeleteMeeting: (String) -> Unit,
    onOpenMeeting: (String) -> Unit,
    modifier: Modifier = Modifier,
    loadFailed: Boolean = false,
    deleteFailed: Boolean = false
) {
    LazyColumn(modifier = modifier.fillMaxSize().padding(8.dp)) {
        if (loadFailed || deleteFailed) {
            item {
                Text(
                    text = stringResource(
                        if (loadFailed) R.string.all_meetings_load_error else R.string.meeting_delete_error
                    ),
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
        items(items = meetings, key = { it.documentId }) { entry ->
            val meeting = entry.meeting
            var showDeleteDialog by remember { mutableStateOf(false) }

            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = meeting.title)
                    Text(text = meeting.description)
                    Text(text = meeting.typeOfMeet)

                    FilledTonalButton(onClick = { onOpenMeeting(entry.documentId) }) {
                        Text(text = stringResource(R.string.action_show_details))
                    }

                    Button(onClick = { showDeleteDialog = true }) {
                        Text(text = stringResource(R.string.action_delete))
                    }
                }
            }

            if (showDeleteDialog) {
                AlertDialog(
                    onDismissRequest = { showDeleteDialog = false },
                    title = { Text(text = stringResource(R.string.confirm_delete_meeting)) },
                    text = { Text(text = stringResource(R.string.confirm_delete_meeting_message)) },
                    confirmButton = {
                        TextButton(onClick = {
                            showDeleteDialog = false
                            onDeleteMeeting(entry.documentId)
                        }) {
                            Text(text = stringResource(R.string.action_delete))
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDeleteDialog = false }) {
                            Text(text = stringResource(R.string.action_cancel))
                        }
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MeetingListPreview() {
    REVMeetTheme {
        ScreenMeetingList(
            meetings = listOf(
                FirestoreMeeting(
                    documentId = "preview",
                    meeting = MeetingModel(title = "Car meet", description = "Meet at the park", typeOfMeet = "Static")
                )
            ),
            onDeleteMeeting = {},
            onOpenMeeting = {}
        )
    }
}
