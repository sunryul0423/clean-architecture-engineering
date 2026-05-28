package com.toss.test.data.remote

import com.toss.test.data.model.AccountDto
import com.toss.test.data.model.TransactionDto
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface TossApiService {
    @POST("accounts")
    suspend fun getAccounts(): List<AccountDto>

    @GET("accounts/{accountId}/transactions")
    suspend fun getTransactions(
        @Path("accountId") accountId: String,
    ): List<TransactionDto>
}
