package org.ianus.revmeet.ui.screens

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch
import org.ianus.revmeet.data.repository.MeetingRepository
import org.ianus.revmeet.models.MeetingModel

@HiltViewModel
class MeetingDetailsViewModel @Inject constructor(
    private val repository: MeetingRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val meeting = mutableStateOf<MeetingModel?>(null)
    private val id: Long = checkNotNull(savedStateHandle["id"])

    init {
        viewModelScope.launch {
            repository.get(id).collect { savedMeeting ->
                meeting.value = savedMeeting
            }
        }
    }

    fun updateMeeting(meeting: MeetingModel) {
        viewModelScope.launch {
            repository.update(meeting)
        }
    }
}