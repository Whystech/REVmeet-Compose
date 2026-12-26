package org.ianus.revmeet.data.repository

import kotlinx.coroutines.flow.Flow
import org.ianus.revmeet.data.room.MeetingDao
import org.ianus.revmeet.models.MeetingModel

class MeetingRepository(private val meetingDao: MeetingDao) {
    fun getAll(): Flow<List<MeetingModel>> = meetingDao.getAll()

    fun get(id: Long): Flow<MeetingModel> = meetingDao.get(id)

    suspend fun insert(meeting: MeetingModel) {
        meetingDao.insert(meeting)
    }

    suspend fun delete(meeting: MeetingModel) {
        meetingDao.delete(meeting)
    }

    suspend fun update(meeting: MeetingModel) {
        meetingDao.update(
            id = meeting.id,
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
    }
}