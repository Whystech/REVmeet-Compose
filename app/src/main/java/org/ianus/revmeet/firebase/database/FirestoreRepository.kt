package org.ianus.revmeet.firebase.database

import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import org.ianus.revmeet.firebase.services.AuthService
import org.ianus.revmeet.firebase.services.FirestoreMeeting
import org.ianus.revmeet.firebase.services.FirestoreService
import org.ianus.revmeet.models.MeetingModel

class FirestoreRepository(
    private val auth: AuthService,
    private val firestore: FirebaseFirestore
) : FirestoreService {
    override fun getAll() = meetings().observeMeetings()

    override fun getMyMeetings() = flow {
        emitAll(meetings().whereEqualTo(OWNER_UID, requireUserId()).observeMeetings())
    }

    override fun get(documentId: String) = flow {
        val uid = requireUserId()
        emitAll(meetings().document(documentId).snapshots().map { snapshot ->
            if (snapshot.exists() && snapshot.getString(OWNER_UID) == uid) {
                snapshot.toMeeting()
            } else {
                null
            }
        })
    }

    override suspend fun insert(meeting: MeetingModel) {
        meetings().add(
            meeting.fields() +
                    (OWNER_UID to requireUserId()) +
                    ("email" to auth.email.orEmpty())
        ).await()
    }

    override suspend fun update(documentId: String, meeting: MeetingModel) {
        meetings().document(documentId).update(meeting.fields()).await()
    }

    override suspend fun delete(documentId: String) {
        meetings().document(documentId).delete().await()
    }

    private fun meetings() = firestore.collection("meetings")

    private fun Query.observeMeetings() = snapshots().map { snapshot ->
        snapshot.documents.map { it.toMeeting() }
    }

    private fun requireUserId() = auth.currentUserId.takeIf { it.isNotBlank() }
        ?: throw FirebaseFirestoreException(
            "Sign in to access meetings",
            FirebaseFirestoreException.Code.UNAUTHENTICATED
        )

    private fun DocumentSnapshot.toMeeting() = FirestoreMeeting(
        documentId = id,
        meeting = checkNotNull(toObject(MeetingModel::class.java)) {
            "Meeting document $id could not be read"
        }
    )

///Helper function for add and update.
    private fun MeetingModel.fields(): Map<String, Any> = mapOf(
        "title" to title,
        "description" to description,
        "typeOfLocation" to typeOfLocation,
        "maxNumberOfParticipants" to maxNumberOfParticipants,
        "startsAt" to startsAt,
        "organizerUserId" to organizerUserId,
        "typeOfMeet" to typeOfMeet,
        "lat" to lat,
        "lng" to lng
    )

    private companion object {
        const val OWNER_UID = "ownerUid"
    }
}
