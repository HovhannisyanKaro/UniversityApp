package com.hovhannisyan.universityapp.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.hovhannisyan.universityapp.data.local.entity.UniversityEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UniversityDao {
    @Query("SELECT * FROM universities ORDER BY name ASC")
    fun observeAll(): Flow<List<UniversityEntity>>

    @Query("SELECT * FROM universities ORDER BY name ASC")
    suspend fun getAll(): List<UniversityEntity>

    @Query("SELECT COUNT(*) FROM universities")
    suspend fun count(): Int

    @Upsert
    suspend fun upsertAll(universities: List<UniversityEntity>)

    @Query("DELETE FROM universities")
    suspend fun clear()

    @Transaction
    suspend fun replaceAll(universities: List<UniversityEntity>) {
        clear()
        upsertAll(universities)
    }
}
