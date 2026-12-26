package org.ianus.revmeet.ui.components.revmeet

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import java.text.DateFormat
import java.time.LocalDate
import java.util.Calendar
import java.util.Date
import org.ianus.revmeet.R

private const val MILLIS_PER_DAY = 86_400_000L

@Composable
fun MeetingStartTimePicker(
    startsAt: Long,
    onStartTimeChange: (Long) -> Unit
) {
    val currentStart = if (startsAt == 0L) {
        null
    } else {
        Calendar.getInstance().apply { timeInMillis = startsAt }
    }

    var choosingDate by rememberSaveable { mutableStateOf(false) }
    var selectedDateMillis by rememberSaveable { mutableStateOf<Long?>(null) }
    var invalidTime by rememberSaveable { mutableStateOf(false) }

    Column {
        OutlinedButton(onClick = {
            invalidTime = false
            choosingDate = true
        }) {
            Text(
                text = if (currentStart == null) {
                    stringResource(R.string.select_start_time)
                } else {
                    val formatted = DateFormat.getDateTimeInstance(
                        DateFormat.MEDIUM,
                        DateFormat.SHORT
                    ).format(Date(startsAt))
                    stringResource(R.string.start_time_value, formatted)
                }
            )
        }

        if (invalidTime) {
            Text(
                text = stringResource(R.string.invalid_start_time),
                color = MaterialTheme.colorScheme.error
            )
        }
    }

    if (choosingDate) {
        val initialDateMillis = currentStart?.let {
            LocalDate.of(
                it.get(Calendar.YEAR),
                it.get(Calendar.MONTH) + 1,
                it.get(Calendar.DAY_OF_MONTH)
            ).toEpochDay() * MILLIS_PER_DAY
        }

        MeetingDatePicker(
            initialDateMillis = initialDateMillis,
            onDateSelected = {
                selectedDateMillis = it
                choosingDate = false
            },
            onDismiss = { choosingDate = false }
        )
    }

    val selectedDate = selectedDateMillis
    if (selectedDate != null) {
        val initialTime = currentStart ?: Calendar.getInstance()

        MeetingTimePicker(
            initialHour = initialTime.get(Calendar.HOUR_OF_DAY),
            initialMinute = initialTime.get(Calendar.MINUTE),
            onTimeSelected = { hour, minute ->
                // DatePicker returns the selected calendar date at UTC midnight.
                val date = LocalDate.ofEpochDay(Math.floorDiv(selectedDate, MILLIS_PER_DAY))
                val timestamp = try {
                    Calendar.getInstance().apply {
                        isLenient = false
                        clear()
                        set(date.year, date.monthValue - 1, date.dayOfMonth, hour, minute)
                    }.timeInMillis
                } catch (error: IllegalArgumentException) {
                    invalidTime = true
                    null
                }
                if (timestamp != null) {
                    if (timestamp == 0L) {
                        invalidTime = true
                    } else {
                        invalidTime = false
                        onStartTimeChange(timestamp)
                    }
                }
                selectedDateMillis = null
            },
            onDismiss = { selectedDateMillis = null }
        )
    }
}