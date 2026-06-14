package com.hovhannisyan.universityapp.core.network

import com.hovhannisyan.universityapp.domain.exception.UnknownException
import com.hovhannisyan.universityapp.domain.util.Resource
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

abstract class NetworkBoundResource<ResultType, RequestType>(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
) {
    protected enum class RESULT { ENABLED, DISABLED, ERROR }

    fun asFlow(): Flow<Resource<ResultType>> = flow {
        emit(Resource.loading(null))

        val cached = fetchFromPersistence().firstOrNull()
        val (decision, decisionError) = shouldFetch(cached)

        val result: Resource<ResultType> = when (decision) {
            RESULT.ENABLED -> {
                val response = fetchFromNetwork()
                val error = isError(response)
                if (error != null) {
                    processErrorResponse(error)
                    Resource.error(error, cached)
                } else {
                    saveNetworkResult(processResponse(cached, response))
                    Resource.success(fetchFromPersistence().firstOrNull())
                }
            }

            RESULT.DISABLED -> Resource.success(fetchFromPersistence().firstOrNull())

            RESULT.ERROR -> Resource.error(decisionError ?: UnknownException(), cached)
        }

        emit(result)
    }.catch { throwable ->
        processErrorResponse(throwable)
        emit(Resource.error(throwable, fetchFromPersistence().firstOrNull()))
    }.flowOn(dispatcher)

    protected open fun shouldFetch(data: ResultType?): Pair<RESULT, Throwable?> = RESULT.DISABLED to null

    protected open fun isError(response: RequestType?): Throwable? = null

    protected open fun processErrorResponse(throwable: Throwable?) {}

    protected open fun processResponse(data: ResultType?, response: RequestType?): ResultType? = null

    protected open suspend fun saveNetworkResult(result: ResultType?) {}

    protected abstract fun fetchFromPersistence(): Flow<ResultType>

    protected open suspend fun fetchFromNetwork(): RequestType? = null
}
