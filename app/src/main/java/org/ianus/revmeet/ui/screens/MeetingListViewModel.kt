package org.ianus.revmeet.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import org.ianus.revmeet.data.repository.MeetingRepository
import org.ianus.revmeet.models.MeetingModel
import org.ianus.revmeet.firebase.services.AuthService

@HiltViewModel
class MeetingListViewModel @Inject constructor(
    private val repository: MeetingRepository,
    private val authService: AuthService
) : ViewModel() {

    private val _meetings = MutableStateFlow<List<MeetingModel>>(emptyList())
    val meetings = _meetings.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAll(authService.email!!).collect { savedMeetings ->
                _meetings.value = savedMeetings
            }
        }
    }
    fun deleteMeeting(meeting: MeetingModel) {
        viewModelScope.launch {
            repository.delete(authService.email!!, meeting)
        }
    }
}