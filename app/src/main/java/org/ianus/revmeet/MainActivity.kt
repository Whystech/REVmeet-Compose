package org.ianus.revmeet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import org.ianus.revmeet.models.MeetingModel
import org.ianus.revmeet.ui.screens.AddMeet
import org.ianus.revmeet.ui.screens.ScreenMeetingList
import org.ianus.revmeet.ui.theme.REVMeetTheme
import timber.log.Timber

// Compose observes additions so the list screen stays in sync.
val meetings = mutableStateListOf<MeetingModel>()

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Timber.plant(Timber.DebugTree())
        Timber.i("REVMeet MainActivity started..")
        setContent {
            REVMeetTheme {
                var showMeetingList by remember { mutableStateOf(false) }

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
                                Icon(
                                    imageVector = Icons.Filled.Menu,
                                    contentDescription = "Menu",
                                    tint = Color.White
                                )
                            },
                            actions = {
                                IconButton(onClick = { showMeetingList = !showMeetingList }) {
                                    Icon(
                                        imageVector = if (showMeetingList) Icons.Filled.Add
                                        else Icons.AutoMirrored.Filled.List,
                                        contentDescription = stringResource(
                                            if (showMeetingList) R.string.open_add_meeting
                                            else R.string.open_meeting_list
                                        ),
                                        tint = Color.White
                                    )
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    // Both screens use the same in-memory meeting list.
                    if (showMeetingList) {
                        ScreenMeetingList(
                            meetings = meetings,
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        AddMeet(modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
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
