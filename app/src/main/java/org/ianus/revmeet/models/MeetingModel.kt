package org.ianus.revmeet.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity
data class MeetingModel(@PrimaryKey(autoGenerate = true)
var id: Long = 0,
var title: String = "",
var description: String = "",
var typeOfLocation : String = "",
var maxNumberOfParticipants: Int = 1,
var startsAt: Long = 0L,
var organizerUserId: Long = 0L,
var typeOfMeet: String = "" ,
var lat : Double = 0.0,
var lng: Double = 0.0,
@ColumnInfo(defaultValue = "''")
///Leftover from Room - leaving it as it might be useful
var email: String = "")


