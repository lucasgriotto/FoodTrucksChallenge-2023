package com.griotto.foodtruck.presentation.utils.errorfactory

import android.content.Context
import androidx.annotation.StringRes
import com.griotto.foodtruck.R

sealed class AppError(
    private val message: String? = null,
    @StringRes private val fallbackMessage: Int = R.string.error_general
) {
    class Connection : AppError(fallbackMessage = R.string.error_connection)

    class DefaultError : AppError()

    fun getErrorMessage(context: Context): String {
        return message ?: context.getString(fallbackMessage)
    }

}