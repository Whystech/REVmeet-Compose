package org.ianus.revmeet.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch
import org.ianus.revmeet.data.repository.MeetingRepository
import org.ianus.revmeet.models.MeetingModel
import org.ianus.revmeet.firebase.services.AuthService

@HiltViewModel
class AddMeetingViewModel @Inject constructor(
    private val repository: MeetingRepository,
    private val authService: AuthService
) : ViewModel() {

    fun addMeeting(
        title: String,
        description: String,
        typeOfMeet: String,
        typeOfLocation: String,
        maxNumberOfParticipants: Int,
        startsAt: Long
    ) {
        viewModelScope.launch {
            val meeting = MeetingModel(
                title = title,
                description = description,
                typeOfMeet = typeOfMeet,
                typeOfLocation = typeOfLocation,
                maxNumberOfParticipants = maxNumberOfParticipants,
                startsAt = startsAt
            )
            repository.insert(authService.email!!, meeting)
        }
    }
}