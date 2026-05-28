package com.toss.test.data.remote

import com.toss.test.data.model.AccountDto
import com.toss.test.data.model.TransactionDto
import javax.inject.Inject

class FakeTossRemoteDataSource @Inject constructor(
    private val apiService: TossApiService,
) : TossRemoteDataSource {
    override suspend fun getAccounts(): List<AccountDto> = apiService.getAccounts()

    override suspend fun getTransactions(accountId: String): List<TransactionDto> =
        apiService.getTransactions(accountId)
}
