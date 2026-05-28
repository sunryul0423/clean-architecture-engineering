package com.toss.test.ui.account

import com.toss.test.domain.model.Account

sealed interface AccountListUiState {
    data object Loading : AccountListUiState

    data class Content(
        val accounts: List<Account>,
    ) : AccountListUiState

    data object Empty : AccountListUiState

    data class Error(
        val message: String,
    ) : AccountListUiState
}
