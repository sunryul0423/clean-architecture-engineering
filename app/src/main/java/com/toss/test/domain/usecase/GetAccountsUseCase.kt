package com.toss.test.domain.usecase

import com.toss.test.domain.repository.AccountRepository
import javax.inject.Inject

class GetAccountsUseCase @Inject constructor(
    private val repository: AccountRepository,
) {
    suspend operator fun invoke() = repository.getAccounts()
}
