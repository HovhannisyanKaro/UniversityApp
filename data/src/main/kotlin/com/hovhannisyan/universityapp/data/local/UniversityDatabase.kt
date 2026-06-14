package com.hovhannisyan.universityapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.hovhannisyan.universityapp.data.local.entity.UniversityEntity

@Database(
    entities = [UniversityEntity::class],
    version = 1,
    exportSchema = false,
)
@TypeConverters(StringListConverter::class)
abstract class UniversityDatabase : RoomDatabase() {
    abstract fun universityDao(): UniversityDao

    companion object {
        const val NAME = "university.db"
    }
}
