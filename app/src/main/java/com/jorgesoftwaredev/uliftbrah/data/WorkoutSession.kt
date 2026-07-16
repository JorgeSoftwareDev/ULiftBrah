package com.jorgesoftwaredev.uliftbrah.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_sess")
data class WorkoutSession (
    @PrimaryKey(autoGenerate =true) val id: Long= 0,
    val date: Long = System.currentTimeMillis(),
    val notes: String=""
)