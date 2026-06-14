package com.hovhannisyan.universityapp.domain.exception

import java.io.IOException

class NetworkException(message: String? = null) : IOException(message)

class ErrorException(message: String, val code: Int? = null) : IOException(message)

class UnknownException(message: String? = null) : IOException(message)
