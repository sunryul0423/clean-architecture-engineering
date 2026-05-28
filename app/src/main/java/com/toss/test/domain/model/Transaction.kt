package com.toss.test.domain.model

import java.time.LocalDateTime

data class Transaction(
    val id: String,
    val accountId: String,
    val title: String,
    val amount: Long,
    val type: TransactionType,
    val occurredAt: LocalDateTime,
)

enum class TransactionType {
    Deposit,
    Withdrawal,
}
