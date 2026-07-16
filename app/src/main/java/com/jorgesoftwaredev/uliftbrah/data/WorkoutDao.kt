package com.jorgesoftwaredev.uliftbrah.data

import androidx.room.Dao
import androidx.room.Insert

@Dao
interface WorkoutDao {
    @Insert
    suspend fun insertSession(session: WorkoutSession): Long

    @Insert
    suspend fun insertSet(set: WorkoutSet)
}