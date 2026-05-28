package com.toss.test.data.repository

import com.toss.test.core.result.AppResult
import com.toss.test.data.model.AccountDto
import com.toss.test.data.model.TransactionDto
import com.toss.test.data.remote.TossRemoteDataSource
import com.toss.test.domain.model.TransactionType
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AccountRepositoryImplTest {
    @Test
    fun `계좌 DTO는 도메인 모델로 변환된다`() = runBlocking {
        val repository = AccountRepositoryImpl(
            remoteDataSource = object : TossRemoteDataSource {
                override suspend fun getAccounts() = listOf(
                    AccountDto(
                        id = "account-1",
                        name = "토스뱅크 통장",
                        bankName = "토스뱅크",
                        accountNumber = "1000-0000-0000",
                        balance = 1_250_000,
                    )
                )

                override suspend fun getTransactions(accountId: String) = emptyList<TransactionDto>()
            }
        )

        val result = repository.getAccounts()

        val account = (result as AppResult.Success).data.single()
        assertEquals("account-1", account.id)
        assertEquals("토스뱅크 통장", account.name)
        assertEquals(1_250_000, account.balance)
    }

    @Test
    fun `출금 DTO는 출금 도메인 타입으로 변환된다`() = runBlocking {
        val repository = AccountRepositoryImpl(
            remoteDataSource = object : TossRemoteDataSource {
                override suspend fun getAccounts() = emptyList<AccountDto>()
                override suspend fun getTransactions(accountId: String) = listOf(
                    TransactionDto(
                        id = "transaction-1",
                        accountId = accountId,
                        title = "편의점",
                        amount = 4_500,
                        type = "WITHDRAWAL",
                        occurredAt = "2026-05-28T12:30:00",
                    )
                )
            }
        )

        val result = repository.getTransactions(accountId = "account-1")

        val transaction = (result as AppResult.Success).data.single()
        assertEquals(TransactionType.Withdrawal, transaction.type)
        assertEquals(4_500, transaction.amount)
    }

    @Test
    fun `원격 조회 실패는 에러 결과로 변환된다`() = runBlocking {
        val repository = AccountRepositoryImpl(
            remoteDataSource = object : TossRemoteDataSource {
                override suspend fun getAccounts(): List<AccountDto> = error("network failed")
                override suspend fun getTransactions(accountId: String) = emptyList<TransactionDto>()
            }
        )

        val result = repository.getAccounts()

        assertTrue(result is AppResult.Error)
        assertEquals("계좌 정보를 불러오지 못했습니다.", (result as AppResult.Error).message)
    }
}
