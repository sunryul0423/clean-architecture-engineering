package com.toss.test.ui.transaction

import com.toss.test.domain.model.Transaction

sealed interface TransactionUiState {
    data object Loading : TransactionUiState

    data class Content(
        val transactions: List<Transaction>,
    ) : TransactionUiState

    data object Empty : TransactionUiState

    data class Error(
        val message: String,
    ) : TransactionUiState
}
