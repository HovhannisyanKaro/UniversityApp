package com.hovhannisyan.universityapp.data.local

import com.hovhannisyan.universityapp.data.local.entity.UniversityEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UniversityStorageImpl @Inject constructor(
    private val dao: UniversityDao,
) : UniversityStorage {
    override fun loadUniversities(): Flow<List<UniversityEntity>> = dao.observeAll()

    override suspend fun getUniversities(): List<UniversityEntity> = dao.getAll()

    override suspend fun saveUniversities(universities: List<UniversityEntity>) =
        dao.upsertAll(universities)

    override suspend fun replaceAll(universities: List<UniversityEntity>) =
        dao.replaceAll(universities)

    override suspend fun deleteAll() = dao.clear()
}
