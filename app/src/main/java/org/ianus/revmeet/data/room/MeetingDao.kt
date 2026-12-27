package org.ianus.revmeet.data.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.ianus.revmeet.models.MeetingModel

@Dao
interface MeetingDao {
      @Query("SELECT * FROM MeetingModel WHERE email = :email")
    fun getAll(email: String): Flow<List<MeetingModel>>

    @Query("SELECT * FROM MeetingModel WHERE id = :id AND email = :email")
    fun get(id: Long, email: String): Flow<MeetingModel?>

    @Insert
    suspend fun insert(meeting: MeetingModel)

    @Query("DELETE FROM MeetingModel WHERE id = :id AND email = :email")
    suspend fun delete(id: Long, email: String): Int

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
          WHERE id = :id AND email = :email
    """)
    suspend fun update(
        id: Long,
        email: String,
        title: String,
        description: String,
        typeOfLocation: String,
        maxNumberOfParticipants: Int,
        startsAt: Long,
        organizerUserId: Long,
        typeOfMeet: String,
        lat: Double,
        lng: Double
    ): Int
}