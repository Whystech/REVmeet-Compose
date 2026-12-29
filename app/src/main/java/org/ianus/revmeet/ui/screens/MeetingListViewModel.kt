package org.ianus.revmeet.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestoreException
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import org.ianus.revmeet.firebase.services.FirestoreMeeting
import org.ianus.revmeet.firebase.services.FirestoreService
import timber.log.Timber

@HiltViewModel
class MeetingListViewModel @Inject constructor(
    private val firestore: FirestoreService
) : ViewModel() {

    private val _meetings = MutableStateFlow<List<FirestoreMeeting>>(emptyList())
    val meetings = _meetings.asStateFlow()
    var loadFailed by mutableStateOf(false)
        private set
    var deleteFailed by mutableStateOf(false)
        private set

    init {
        viewModelScope.launch {
            firestore.getMyMeetings()
                .catch { error ->
                    Timber.e(error, "Could not load my meetings")
                    loadFailed = true
                }
                .collect { savedMeetings -> _meetings.value = savedMeetings }
        }
    }
    fun deleteMeeting(documentId: String) {
        deleteFailed = false
        viewModelScope.launch {
            try {
                firestore.delete(documentId)
            } catch (error: FirebaseFirestoreException) {
                Timber.e(error, "Could not delete meeting")
                deleteFailed = true
            }
        }
    }
}