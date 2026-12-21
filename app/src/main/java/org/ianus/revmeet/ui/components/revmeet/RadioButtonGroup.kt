package org.ianus.revmeet.ui.components.revmeet

import CreateText
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ianus.revmeet.R
import org.ianus.revmeet.ui.theme.REVMeetTheme

@Composable
fun RadioButtonGroup(
    modifier: Modifier = Modifier,
    onMeetTypeChange: (String) -> Unit) {

    val radioOptions = listOf(
        stringResource(R.string.stationary),
        stringResource(R.string.driving),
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


@Preview(showBackground = true)
@Composable
fun RadioButtonGroupPreview() {
    REVMeetTheme {
        RadioButtonGroup(onMeetTypeChange = {})
    }
}