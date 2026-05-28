package com.toss.test.domain.repository

import com.toss.test.core.result.AppResult
import com.toss.test.domain.model.Account
import com.toss.test.domain.model.Transaction

interface AccountRepository {
    suspend fun getAccounts(): AppResult<List<Account>>

    suspend fun getTransactions(accountId: String): AppResult<List<Transaction>>
}
