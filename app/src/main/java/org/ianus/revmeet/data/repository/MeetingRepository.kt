package org.ianus.revmeet.data.repository

import kotlinx.coroutines.flow.Flow
import org.ianus.revmeet.data.room.MeetingDao
import org.ianus.revmeet.models.MeetingModel
import timber.log.Timber

class MeetingRepository(private val meetingDao: MeetingDao) {
    fun getAll(email: String): Flow<List<MeetingModel>> =
        meetingDao.getAll(email)

    fun get(email: String, id: Long): Flow<MeetingModel?> =
        meetingDao.get(id = id, email = email)

    suspend fun insert(email: String, meeting: MeetingModel) {
        meetingDao.insert(meeting.copy(email = email))
    }

    suspend fun delete(email: String, meeting: MeetingModel) {
        val deleted = meetingDao.delete(id = meeting.id, email = email)
        if (deleted == 0) Timber.w("Delete did not match a meeting for this user")
    }

    suspend fun update(email: String, meeting: MeetingModel) {
        val updated = meetingDao.update(
            id = meeting.id,
            email = email,
            title = meeting.title,
            description = meeting.description,
            typeOfLocation = meeting.typeOfLocation,
            maxNumberOfParticipants = meeting.maxNumberOfParticipants,
            startsAt = meeting.startsAt,
            organizerUserId = meeting.organizerUserId,
            typeOfMeet = meeting.typeOfMeet,
            lat = meeting.lat,
            lng = meeting.lng
        )
        if (updated == 0) Timber.w("Update did not match a meeting for this user")
    }
}