package com.griotto.foodtruck.data.repository

import com.griotto.foodtruck.domain.util.Response
import timber.log.Timber

suspend fun <T> safeRepositoryCall(block: suspend () -> T): Response<T> {
    return try {
        Response.Success(block())
    } catch (e: Throwable) {
        Timber.e(e)
        Response.Error(e)
    }
}
