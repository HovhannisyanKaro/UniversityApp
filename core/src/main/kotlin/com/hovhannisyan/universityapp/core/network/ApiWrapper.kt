package com.hovhannisyan.universityapp.core.network

sealed interface ApiWrapper<out T> {
    data class Success<out T>(val value: T?) : ApiWrapper<T>
    data class Error(val code: Int? = null, val error: String? = null) : ApiWrapper<Nothing>
    data object NetworkError : ApiWrapper<Nothing>
    data object UnknownError : ApiWrapper<Nothing>
}
