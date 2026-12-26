package org.ianus.revmeet.data.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.ianus.revmeet.models.MeetingModel

@Dao
interface MeetingDao {
    @Query("SELECT * FROM MeetingModel")
    fun getAll(): Flow<List<MeetingModel>>

    @Query("SELECT * FROM MeetingModel WHERE id = :id")
    fun get(id: Long): Flow<MeetingModel>

    @Insert
    suspend fun insert(meeting: MeetingModel)

    @Delete
    suspend fun delete(meeting: MeetingModel)

    @Query("""
        UPDATE MeetingModel SET
            title = :title,
            description = :description,
            typeOfLocation = :typeOfLocation,
            maxNumberOfParticipants = :maxNumberOfParticipants,
            startsAt = :startsAt,
            organizerUserId = :organizerUserId,
            typeOfMeet = :typeOfMeet,
            lat = :lat,
            lng = :lng
        WHERE id = :id
    """)
    suspend fun update(
        id: Long,
        title: String,
        description: String,
        typeOfLocation: String,
        maxNumberOfParticipants: Int,
        startsAt: Long,
        organizerUserId: Long,
        typeOfMeet: String,
        lat: Double,
        lng: Double
    )
}