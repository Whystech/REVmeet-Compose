package org.ianus.revmeet.data.repository

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import org.ianus.revmeet.data.room.AppDatabase
import org.ianus.revmeet.data.room.MeetingDao
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Module
@InstallIn(SingletonComponent::class)
object RoomModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "revmeet_database"
        ).build()

    @Provides
    fun provideMeetingDao(database: AppDatabase): MeetingDao =
        database.meetingDao()

    @Provides
    fun provideMeetingRepository(dao: MeetingDao): MeetingRepository =
        MeetingRepository(dao)
}