package com.avenlo.app.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [TaskEntity::class], version = 1, exportSchema = true)
abstract class AvenloDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}