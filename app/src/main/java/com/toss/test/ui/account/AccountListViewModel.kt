package com.toss.test.ui.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.toss.test.core.result.AppResult
import com.toss.test.domain.model.Account
import com.toss.test.domain.usecase.GetAccountsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountListViewModel @Inject constructor(
    private val getAccountsUseCase: GetAccountsUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<AccountListUiState>(AccountListUiState.Loading)
    val uiState: StateFlow<AccountListUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun findAccount(accountId: String?): Account? {
        if (accountId == null) return null

        return (uiState.value as? AccountListUiState.Content)
            ?.accounts
            ?.firstOrNull { it.id == accountId }
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = AccountListUiState.Loading
            _uiState.value = when (val result = getAccountsUseCase()) {
                is AppResult.Error -> AccountListUiState.Error(result.message)
                AppResult.Loading -> AccountListUiState.Loading
                is AppResult.Success -> {
                    if (result.data.isEmpty()) {
                        AccountListUiState.Empty
                    } else {
                        AccountListUiState.Content(result.data)
                    }
                }
            }
        }
    }
}
