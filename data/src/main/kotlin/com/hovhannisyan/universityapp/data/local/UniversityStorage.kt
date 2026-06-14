package com.hovhannisyan.universityapp.data.local

import com.hovhannisyan.universityapp.data.local.entity.UniversityEntity
import kotlinx.coroutines.flow.Flow

interface UniversityStorage {
    fun loadUniversities(): Flow<List<UniversityEntity>>
    suspend fun getUniversities(): List<UniversityEntity>
    suspend fun saveUniversities(universities: List<UniversityEntity>)
    suspend fun replaceAll(universities: List<UniversityEntity>)
    suspend fun deleteAll()
}
