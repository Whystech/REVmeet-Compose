package org.ianus.revmeet.ui.components.revmeet

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import org.ianus.revmeet.R

@Composable
fun LocationTypeDropdown(
    selectedType: String,
    onLocationTypeChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val locationTypes = stringArrayResource(R.array.type_of_location)

    Box {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (selectedType.isEmpty()) {
                    stringResource(R.string.select_location_type)
                } else {
                    selectedType
                }
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            locationTypes.forEach { locationType ->
                DropdownMenuItem(
                    text = { Text(text = locationType) },
                    onClick = {
                        onLocationTypeChange(locationType)
                        expanded = false
                    }
                )
            }
        }
    }
}