package com.toss.test.ui.transaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.toss.test.core.result.AppResult
import com.toss.test.domain.usecase.GetTransactionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val getTransactionsUseCase: GetTransactionsUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<TransactionUiState>(TransactionUiState.Loading)
    val uiState: StateFlow<TransactionUiState> = _uiState.asStateFlow()

    private var currentAccountId: String? = null

    fun load(accountId: String) {
        currentAccountId = accountId
        refresh()
    }

    fun refresh() {
        val accountId = currentAccountId ?: return
        viewModelScope.launch {
            _uiState.value = TransactionUiState.Loading
            _uiState.value = when (val result = getTransactionsUseCase(accountId)) {
                is AppResult.Error -> TransactionUiState.Error(result.message)
                AppResult.Loading -> TransactionUiState.Loading
                is AppResult.Success -> {
                    if (result.data.isEmpty()) {
                        TransactionUiState.Empty
                    } else {
                        TransactionUiState.Content(
                            transactions = result.data,
                        )
                    }
                }
            }
        }
    }
}
