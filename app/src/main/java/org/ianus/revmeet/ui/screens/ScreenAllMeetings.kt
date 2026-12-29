package org.ianus.revmeet.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import java.text.DateFormat
import java.util.Date
import org.ianus.revmeet.R

@Composable
fun ScreenAllMeetings(viewModel: AllMeetingsViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()
    Box(
        modifier = Modifier.fillMaxSize().padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        when (val current = state) {
            AllMeetingsState.Loading -> CircularProgressIndicator()
            AllMeetingsState.Error -> Text(stringResource(R.string.all_meetings_load_error))
            is AllMeetingsState.Loaded -> {
                if (current.meetings.isEmpty()) {
                    Text(stringResource(R.string.all_meetings_empty))
                } else {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(current.meetings, key = { it.documentId }) { entry ->
                            val meeting = entry.meeting
                            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text("Title:")
                                    Text(meeting.title)
                                    Text("Type of Meet:")
                                    Text(meeting.typeOfMeet)
                                    Text("Type of Location:")
                                    Text(meeting.typeOfLocation)
                                    if (meeting.startsAt != 0L) {
                                        Text(DateFormat.getDateTimeInstance(
                                            DateFormat.MEDIUM, DateFormat.SHORT
                                        ).format(Date(meeting.startsAt)))
                                    }
                                    Text("Organizer")
                                    Text(meeting.email)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
