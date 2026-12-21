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
import org.ianus.revmeet.ui.theme.REVMeetTheme

@Composable
fun ScreenMeetingList(meetings: List<MeetingModel>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize().padding(8.dp)) {
        items(meetings) { meeting ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = meeting.title)
                    Text(text = meeting.description)
                    Text(text = meeting.typeOfMeet)
                }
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
                MeetingModel(title = "Car meet", description = "Meet at the park", typeOfMeet = "Static")
            )
        )
    }
}
