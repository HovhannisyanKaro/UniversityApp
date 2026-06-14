package com.hovhannisyan.universityapp.data.remote

import com.hovhannisyan.universityapp.core.network.ApiWrapper
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException

suspend fun <T> safeApiCall(call: suspend () -> T): ApiWrapper<T> = try {
    ApiWrapper.Success(call())
} catch (e: CancellationException) {
    throw e
} catch (e: HttpException) {
    ApiWrapper.Error(code = e.code(), error = e.message())
} catch (e: IOException) {
    ApiWrapper.NetworkError
} catch (e: Exception) {
    ApiWrapper.UnknownError
}
