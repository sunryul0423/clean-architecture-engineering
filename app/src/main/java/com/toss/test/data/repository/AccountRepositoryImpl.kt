package com.toss.test.data.repository

import com.toss.test.core.result.AppResult
import com.toss.test.core.result.runSuspendCatching
import com.toss.test.data.model.AccountDto
import com.toss.test.data.model.TransactionDto
import com.toss.test.data.remote.TossRemoteDataSource
import com.toss.test.domain.model.Account
import com.toss.test.domain.model.Transaction
import com.toss.test.domain.model.TransactionType
import com.toss.test.domain.repository.AccountRepository
import java.time.LocalDateTime
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor(
    private val remoteDataSource: TossRemoteDataSource,
) : AccountRepository {
    override suspend fun getAccounts(): AppResult<List<Account>> = runSuspendCatching(
        errorMessage = "계좌 정보를 불러오지 못했습니다.",
    ) {
        remoteDataSource.getAccounts().map { it.toDomain() }
    }

    override suspend fun getTransactions(accountId: String): AppResult<List<Transaction>> = runSuspendCatching(
        errorMessage = "거래내역을 불러오지 못했습니다.",
    ) {
        remoteDataSource.getTransactions(accountId).map { it.toDomain() }
    }
}

private fun AccountDto.toDomain() = Account(
    id = id,
    name = name,
    bankName = bankName,
    accountNumber = accountNumber,
    balance = balance,
)

private fun TransactionDto.toDomain() = Transaction(
    id = id,
    accountId = accountId,
    title = title,
    amount = amount,
    type = when (type) {
        "DEPOSIT" -> TransactionType.Deposit
        "WITHDRAWAL" -> TransactionType.Withdrawal
        else -> TransactionType.Withdrawal
    },
    occurredAt = LocalDateTime.parse(occurredAt),
)
