package com.toss.test.domain.usecase

import com.toss.test.core.result.AppResult
import com.toss.test.domain.model.Transaction
import com.toss.test.domain.model.TransactionType
import com.toss.test.domain.repository.AccountRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class GetTransactionsUseCaseTest {
    @Test
    fun `거래내역은 최신순으로 정렬된다`() = runBlocking {
        val old = transaction(id = "old", occurredAt = LocalDateTime.parse("2026-05-25T10:00:00"))
        val newest = transaction(id = "newest", occurredAt = LocalDateTime.parse("2026-05-28T10:00:00"))
        val middle = transaction(id = "middle", occurredAt = LocalDateTime.parse("2026-05-26T10:00:00"))
        val useCase = GetTransactionsUseCase(
            repository = object : AccountRepository {
                override suspend fun getAccounts() = AppResult.Success(emptyList<com.toss.test.domain.model.Account>())
                override suspend fun getTransactions(accountId: String) = AppResult.Success(listOf(old, newest, middle))
            }
        )

        val result = useCase(accountId = "account-1")

        val transactions = (result as AppResult.Success).data
        assertEquals(listOf("newest", "middle", "old"), transactions.map { it.id })
    }

    private fun transaction(
        id: String,
        occurredAt: LocalDateTime,
    ) = Transaction(
        id = id,
        accountId = "account-1",
        title = "테스트 거래",
        amount = 10_000,
        type = TransactionType.Deposit,
        occurredAt = occurredAt,
    )
}
