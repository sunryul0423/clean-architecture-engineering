package com.toss.test.domain.model

data class Account(
    val id: String,
    val name: String,
    val bankName: String,
    val accountNumber: String,
    val balance: Long,
)
