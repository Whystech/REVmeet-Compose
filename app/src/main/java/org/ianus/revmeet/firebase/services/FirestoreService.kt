package org.ianus.revmeet.firebase.services

import kotlinx.coroutines.flow.Flow
import org.ianus.revmeet.models.MeetingModel

data class FirestoreMeeting(val documentId: String, val meeting: MeetingModel)

interface FirestoreService {
    fun getAll(): Flow<List<FirestoreMeeting>>
    fun getMyMeetings(): Flow<List<FirestoreMeeting>>
    fun get(documentId: String): Flow<FirestoreMeeting?>
    suspend fun insert(meeting: MeetingModel)
    suspend fun update(documentId: String, meeting: MeetingModel)
    suspend fun delete(documentId: String)
}
