package org.ianus.revmeet.ui.components.revmeet

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import kotlin.math.roundToInt
import org.ianus.revmeet.R

@Composable
fun ParticipantLimitSlider(
    limit: Int,
    onLimitChange: (Int) -> Unit
) {
    val minimum = 2
    val maximum = 50

    Column {
        Text(text = stringResource(R.string.participant_limit_value, limit))

        if (limit !in minimum..maximum) {
            Text(
                text = stringResource(R.string.participant_limit_out_of_range),
                color = MaterialTheme.colorScheme.error
            )
        }

        Slider(
            value = limit.coerceIn(minimum, maximum).toFloat(),
            onValueChange = { onLimitChange(it.roundToInt()) },
            valueRange = minimum.toFloat()..maximum.toFloat(),
            steps = maximum - minimum - 1
        )
    }
}