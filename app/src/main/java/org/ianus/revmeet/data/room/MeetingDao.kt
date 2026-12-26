package org.ianus.revmeet.data.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import org.ianus.revmeet.models.MeetingModel

@Dao
interface MeetingDao {
    @Query("SELECT * FROM MeetingModel")
    fun getAll(): Flow<List<MeetingModel>>

    @Insert
    suspend fun insert(meeting: MeetingModel)

    @Delete
    suspend fun delete(meeting: MeetingModel)

    @Update
    suspend fun update(meeting: MeetingModel)
}