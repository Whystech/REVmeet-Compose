package org.ianus.revmeet.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestoreException
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch
import org.ianus.revmeet.firebase.services.FirestoreService
import org.ianus.revmeet.models.MeetingModel
import timber.log.Timber

@HiltViewModel
class AddMeetingViewModel @Inject constructor(
    private val firestore: FirestoreService
) : ViewModel() {
    var isSaving by mutableStateOf(false)
        private set
    var saveFailed by mutableStateOf(false)
        private set

    fun addMeeting(
        title: String,
        description: String,
        typeOfMeet: String,
        typeOfLocation: String,
        maxNumberOfParticipants: Int,
        startsAt: Long
    ) {
        if (isSaving) return
        isSaving = true
        saveFailed = false
        viewModelScope.launch {
            val meeting = MeetingModel(
                title = title,
                description = description,
                typeOfMeet = typeOfMeet,
                typeOfLocation = typeOfLocation,
                maxNumberOfParticipants = maxNumberOfParticipants,
                startsAt = startsAt
            )
            try {
                firestore.insert(meeting)
            } catch (error: FirebaseFirestoreException) {
                Timber.e(error, "Could not save meeting")
                saveFailed = true
            } finally {
                isSaving = false
            }
        }
    }
}