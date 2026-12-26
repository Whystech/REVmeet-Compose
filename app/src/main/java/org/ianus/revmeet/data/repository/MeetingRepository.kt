package org.ianus.revmeet.data.repository

import kotlinx.coroutines.flow.Flow
import org.ianus.revmeet.data.room.MeetingDao
import org.ianus.revmeet.models.MeetingModel

class MeetingRepository(private val meetingDao: MeetingDao) {
    fun getAll(): Flow<List<MeetingModel>> = meetingDao.getAll()

    suspend fun insert(meeting: MeetingModel) {
        meetingDao.insert(meeting)
    }

    suspend fun delete(meeting: MeetingModel) {
        meetingDao.delete(meeting)
    }

    suspend fun update(meeting: MeetingModel) {
        meetingDao.update(meeting)
    }
}