package org.ianus.revmeet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ianus.revmeet.ui.theme.REVMeetTheme
import timber.log.Timber
import org.ianus.revmeet.models.MeetingModel


val meetings = ArrayList<MeetingModel>()
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Timber.plant(Timber.DebugTree())
        Timber.i("REVMeet MainActivity started..")
        setContent {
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
                    }
                )
                { innerPadding ->
                    AddMeet(
                        modifier = Modifier.padding(innerPadding)
                    )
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

// Customized error handling to be able to trigger errors for both title and description.
@Composable
fun AddMeet(modifier: Modifier = Modifier) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf ("")}
    var showTitleError by remember { mutableStateOf(false) }
    var showDescriptionError by remember { mutableStateOf(false) }
    var typeOfMeet by remember { mutableStateOf ("Static")}
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(all = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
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
            label = { Text(stringResource(id = R.string.text_titleHint)) },
            trailingIcon = {
                if (showTitleError)
                    Icon(
                        Icons.Filled.Warning, "error",
                        tint = MaterialTheme.colorScheme.error
                    )
                else
                    Icon(
                        Icons.Default.Edit, contentDescription = "add/edit",
                        tint = Color.Black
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
            label = { Text(stringResource(id = R.string.text_descriptionHint)) },
            trailingIcon = {
                if (showDescriptionError)
                    Icon(
                        Icons.Filled.Warning, "error",
                        tint = MaterialTheme.colorScheme.error
                    )
                else
                    Icon(
                        Icons.Default.Edit, contentDescription = "add/edit",
                        tint = Color.Black
                    )
            } ,
            supportingText = { ShowSupportText(showDescriptionError) }
        )



        RadioButtonGroup(onMeetTypeChange = { selectedType ->
            typeOfMeet = selectedType
        })

        Button(
            onClick = {
                if (title.isEmpty())  {
                    showTitleError = true
                }
                else if (description.isEmpty()) {
                    showDescriptionError = true
                }
                else {
                    addMeet(title, description, typeOfMeet)
                }
            },
            modifier = Modifier.align(Alignment.CenterHorizontally),
            elevation = ButtonDefaults.buttonElevation(20.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add")
            Spacer(modifier = Modifier.width(width = 4.dp))
            Text(stringResource(id = R.string.button_addMeet))
        }
    }
}

@Composable
fun RadioButtonGroup(
    modifier: Modifier = Modifier,
    onMeetTypeChange: (String) -> Unit) {

    val radioOptions = listOf(
        stringResource(R.string.stationary),
        stringResource(R.string.driving)
    )
    var meetType by remember { mutableStateOf(radioOptions[0]) }
    OutlinedCard(
        modifier = Modifier.fillMaxWidth()

    ) {


        Column(
            modifier = modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {

            Text(
                text = "Type of Meeting")

            radioOptions.forEach { meetTypeText ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(

                        selected = (meetTypeText == meetType),
                        onClick = {
                            meetType = meetTypeText
                            onMeetTypeChange(meetType)
                        }
                    )
                    Text(
                        text = meetTypeText,
                        fontSize = 20.sp,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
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
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
