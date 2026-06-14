package com.hovhannisyan.universityapp.domain.util

data class Resource<out T>(val status: Status, val data: T?, val error: Throwable?) {
    enum class Status { SUCCESS, ERROR, LOADING }

    companion object {
        fun <T> success(data: T?): Resource<T> = Resource(Status.SUCCESS, data, null)
        fun <T> error(error: Throwable, data: T?): Resource<T> = Resource(Status.ERROR, data, error)
        fun <T> loading(data: T?): Resource<T> = Resource(Status.LOADING, data, null)
    }
}
