package com.toss.test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.toss.test.domain.model.Account
import com.toss.test.ui.account.AccountListScreen
import com.toss.test.ui.account.AccountListUiState
import com.toss.test.ui.account.AccountListViewModel
import com.toss.test.ui.theme.TossTestAppTheme
import com.toss.test.ui.transaction.TransactionScreen
import com.toss.test.ui.transaction.TransactionViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TossTestAppTheme {
                TossTestAppApp()
            }
        }
    }
}

@Composable
fun TossTestAppApp(
    accountListViewModel: AccountListViewModel = hiltViewModel(),
    transactionViewModel: TransactionViewModel = hiltViewModel(),
) {
    var selectedAccountId by rememberSaveable { mutableStateOf<String?>(null) }
    val account = accountListViewModel.findAccount(selectedAccountId)

    if (account == null) {
        val uiState by accountListViewModel.uiState.collectAsStateWithLifecycle()
        AccountListScreen(
            uiState = uiState,
            onAccountClick = { selectedAccountId = it.id },
            onRefresh = accountListViewModel::refresh,
        )
    } else {
        LaunchedEffect(account.id) {
            transactionViewModel.load(account.id)
        }

        val uiState by transactionViewModel.uiState.collectAsStateWithLifecycle()

        BackHandler {
            selectedAccountId = null
        }

        TransactionScreen(
            account = account,
            uiState = uiState,
            onBack = { selectedAccountId = null },
            onRefresh = transactionViewModel::refresh,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TossTestAppPreview() {
    TossTestAppTheme {
        AccountListScreen(
            uiState = AccountListUiState.Content(
                accounts = listOf(
                    Account(
                        id = "preview",
                        name = "토스뱅크 통장",
                        bankName = "토스뱅크",
                        accountNumber = "1000-0000-0000",
                        balance = 1_000_000,
                    ),
                ),
            ),
            onAccountClick = {},
            onRefresh = {},
        )
    }
}
