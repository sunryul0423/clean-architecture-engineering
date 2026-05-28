package com.toss.test.domain.usecase

import com.toss.test.core.result.AppResult
import com.toss.test.domain.repository.AccountRepository
import javax.inject.Inject

class GetTransactionsUseCase @Inject constructor(
    private val repository: AccountRepository,
) {
    suspend operator fun invoke(accountId: String) = when (val result = repository.getTransactions(accountId)) {
        AppResult.Loading -> result
        is AppResult.Error -> result
        is AppResult.Success -> AppResult.Success(
            result.data.sortedByDescending { it.occurredAt },
        )
    }
}
