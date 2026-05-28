package com.toss.test.core.result

import kotlinx.coroutines.CancellationException

suspend fun <T> runSuspendCatching(
    errorMessage: String,
    block: suspend () -> T,
): AppResult<T> {
    return try {
        AppResult.Success(block())
    } catch (throwable: Throwable) {
        if (throwable is CancellationException) {
            throw throwable
        }

        AppResult.Error(
            message = errorMessage,
            throwable = throwable,
        )
    }
}
