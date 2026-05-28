package com.toss.test.data.model

data class TransactionDto(
    val id: String,
    val accountId: String,
    val title: String,
    val amount: Long,
    val type: String,
    val occurredAt: String,
)
