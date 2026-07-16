package com.jorgesoftwaredev.uliftbrah.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Exercise::class, WorkoutSession::class, WorkoutSet::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun exerciseDao(): ExerciseDao
    abstract fun workoutDao(): WorkoutDao
}