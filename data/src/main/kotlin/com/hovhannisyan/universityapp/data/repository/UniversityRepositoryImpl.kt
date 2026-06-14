package com.hovhannisyan.universityapp.data.repository

import com.hovhannisyan.universityapp.core.di.IoDispatcher
import com.hovhannisyan.universityapp.core.network.ApiWrapper
import com.hovhannisyan.universityapp.core.network.NetworkBoundResource
import com.hovhannisyan.universityapp.data.local.UniversityStorage
import com.hovhannisyan.universityapp.data.mapper.toDomainList
import com.hovhannisyan.universityapp.data.mapper.toDomainListFromEntities
import com.hovhannisyan.universityapp.data.mapper.toEntityList
import com.hovhannisyan.universityapp.data.remote.UniversityNetworkPort
import com.hovhannisyan.universityapp.data.remote.UniversityWebService
import com.hovhannisyan.universityapp.data.remote.dto.UniversityDto
import com.hovhannisyan.universityapp.domain.exception.ErrorException
import com.hovhannisyan.universityapp.domain.exception.NetworkException
import com.hovhannisyan.universityapp.domain.exception.UnknownException
import com.hovhannisyan.universityapp.domain.model.University
import com.hovhannisyan.universityapp.domain.repository.UniversityRepository
import com.hovhannisyan.universityapp.domain.util.Resource
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UniversityRepositoryImpl @Inject constructor(
    private val networkPort: UniversityNetworkPort,
    private val storage: UniversityStorage,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : UniversityRepository {
    override fun getUniversities(): Flow<Resource<List<University>>> =
        object : NetworkBoundResource<List<University>, ApiWrapper<List<UniversityDto>>>(ioDispatcher) {
            override fun fetchFromPersistence(): Flow<List<University>> =
                storage.loadUniversities().map { it.toDomainListFromEntities() }

            override fun shouldFetch(data: List<University>?): Pair<RESULT, Throwable?> =
                RESULT.ENABLED to null

            override suspend fun fetchFromNetwork(): ApiWrapper<List<UniversityDto>> =
                networkPort.getUniversities(UniversityWebService.DEFAULT_COUNTRY)

            override fun isError(response: ApiWrapper<List<UniversityDto>>?): Throwable? =
                when (response) {
                    null -> UnknownException()
                    is ApiWrapper.NetworkError -> NetworkException()
                    is ApiWrapper.UnknownError -> UnknownException()
                    is ApiWrapper.Error -> ErrorException(response.error ?: "Server error", response.code)
                    is ApiWrapper.Success -> null
                }

            override fun processResponse(
                data: List<University>?,
                response: ApiWrapper<List<UniversityDto>>?,
            ): List<University>? = when (response) {
                is ApiWrapper.Success -> response.value?.toDomainList()
                else -> data
            }

            override suspend fun saveNetworkResult(result: List<University>?) {
                result?.let { storage.replaceAll(it.toEntityList()) }
            }
        }.asFlow()

    override fun loadUniversities(): Flow<List<University>> =
        storage.loadUniversities().map { it.toDomainListFromEntities() }
}
