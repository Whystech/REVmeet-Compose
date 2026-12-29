package org.ianus.revmeet.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import org.ianus.revmeet.firebase.services.FirestoreMeeting
import org.ianus.revmeet.firebase.services.FirestoreService
import timber.log.Timber

sealed interface AllMeetingsState {
    data object Loading : AllMeetingsState
    data object Error : AllMeetingsState
    data class Loaded(val meetings: List<FirestoreMeeting>) : AllMeetingsState
}

@HiltViewModel
class AllMeetingsViewModel @Inject constructor(firestore: FirestoreService) : ViewModel() {
    val state = firestore.getAll()
        .map<List<FirestoreMeeting>, AllMeetingsState> { AllMeetingsState.Loaded(it) }
        .catch { error ->
            Timber.e(error, "Could not load meetings")
            emit(AllMeetingsState.Error)
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(replayExpirationMillis = 0),
            AllMeetingsState.Loading
        )
}
