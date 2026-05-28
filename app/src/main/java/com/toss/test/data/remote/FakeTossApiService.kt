package com.toss.test.data.remote

import com.toss.test.core.network.NetworkConfig
import com.toss.test.data.model.AccountDto
import com.toss.test.data.model.TransactionDto
import kotlinx.coroutines.delay
import javax.inject.Inject

class FakeTossApiService @Inject constructor() : TossApiService {
    override suspend fun getAccounts(): List<AccountDto> {
        delay(NetworkConfig.MOCK_DELAY_MILLIS)
        return accounts
    }

    override suspend fun getTransactions(accountId: String): List<TransactionDto> {
        delay(NetworkConfig.MOCK_DELAY_MILLIS)
        return transactions.filter { it.accountId == accountId }
    }

    private val accounts = listOf(
        AccountDto(
            id = "account-toss-bank",
            name = "토스뱅크 통장",
            bankName = "토스뱅크",
            accountNumber = "1000-5829-1234",
            balance = 2_450_000,
        ),
        AccountDto(
            id = "account-saving",
            name = "비상금 모으기",
            bankName = "토스뱅크",
            accountNumber = "2000-1100-7788",
            balance = 840_000,
        ),
        AccountDto(
            id = "account-pay",
            name = "생활비 계좌",
            bankName = "국민은행",
            accountNumber = "333301-04-158920",
            balance = 315_200,
        ),
    )

    private val transactions = listOf(
        TransactionDto(
            id = "tx-1",
            accountId = "account-toss-bank",
            title = "월급",
            amount = 3_200_000,
            type = "DEPOSIT",
            occurredAt = "2026-05-25T09:10:00",
        ),
        TransactionDto(
            id = "tx-2",
            accountId = "account-toss-bank",
            title = "카페",
            amount = 5_800,
            type = "WITHDRAWAL",
            occurredAt = "2026-05-28T12:40:00",
        ),
        TransactionDto(
            id = "tx-3",
            accountId = "account-toss-bank",
            title = "교통카드 충전",
            amount = 50_000,
            type = "WITHDRAWAL",
            occurredAt = "2026-05-26T08:20:00",
        ),
        TransactionDto(
            id = "tx-4",
            accountId = "account-saving",
            title = "자동저축",
            amount = 100_000,
            type = "DEPOSIT",
            occurredAt = "2026-05-27T18:00:00",
        ),
        TransactionDto(
            id = "tx-5",
            accountId = "account-pay",
            title = "마트",
            amount = 64_300,
            type = "WITHDRAWAL",
            occurredAt = "2026-05-28T19:30:00",
        ),
        TransactionDto(
            id = "tx-6",
            accountId = "account-pay",
            title = "친구 송금",
            amount = 35_000,
            type = "DEPOSIT",
            occurredAt = "2026-05-24T21:15:00",
        ),
    )
}
