package com.griotto.foodtruck.presentation.utils.errorfactory

import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

object ErrorFactory {

    fun getError(throwable: Throwable): AppError {
        return when (throwable) {
            is UnknownHostException, is SocketTimeoutException, is ConnectException -> AppError.Connection()
            else -> AppError.DefaultError()
        }
    }

}