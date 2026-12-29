package org.ianus.revmeet.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestoreException
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import org.ianus.revmeet.firebase.services.FirestoreService
import org.ianus.revmeet.models.MeetingModel
import org.ianus.revmeet.navigation.MeetingDetails
import timber.log.Timber

@HiltViewModel
class MeetingDetailsViewModel @Inject constructor(
    private val firestore: FirestoreService,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    var meeting by mutableStateOf<MeetingModel?>(null)
        private set
    var isLoading by mutableStateOf(true)
        private set
    var loadFailed by mutableStateOf(false)
        private set
    var saveFailed by mutableStateOf(false)
        private set
    var isSaving by mutableStateOf(false)
        private set
    val documentId: String = checkNotNull(savedStateHandle[MeetingDetails.idArg])

    init {
        viewModelScope.launch {
            firestore.get(documentId)
                .catch { error ->
                    Timber.e(error, "Could not load meeting")
                    loadFailed = true
                    isLoading = false
                }
                .collect { savedMeeting ->
                    meeting = savedMeeting?.meeting
                    isLoading = false
                }
        }
    }

    fun updateMeeting(meeting: MeetingModel) {
        if (isSaving) return
        saveFailed = false
        isSaving = true
        viewModelScope.launch {
            try {
                firestore.update(documentId, meeting)
            } catch (error: FirebaseFirestoreException) {
                Timber.e(error, "Could not update meeting")
                saveFailed = true
            } finally {
                isSaving = false
            }
        }
    }
}