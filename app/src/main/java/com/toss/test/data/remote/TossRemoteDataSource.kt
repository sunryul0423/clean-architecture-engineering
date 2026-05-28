package com.toss.test.data.remote

import com.toss.test.data.model.AccountDto
import com.toss.test.data.model.TransactionDto

interface TossRemoteDataSource {
    suspend fun getAccounts(): List<AccountDto>

    suspend fun getTransactions(accountId: String): List<TransactionDto>
}
