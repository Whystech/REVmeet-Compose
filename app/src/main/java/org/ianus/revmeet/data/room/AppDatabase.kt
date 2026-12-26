package org.ianus.revmeet.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import org.ianus.revmeet.models.MeetingModel

@Database(
    entities = [MeetingModel::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun meetingDao(): MeetingDao
}