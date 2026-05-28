package com.toss.test.ui.transaction

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.toss.test.domain.model.Account
import com.toss.test.domain.model.Transaction
import com.toss.test.domain.model.TransactionType
import com.toss.test.ui.component.EmptyContent
import com.toss.test.ui.component.ErrorContent
import com.toss.test.ui.component.LoadingContent
import java.text.NumberFormat
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionScreen(
    account: Account,
    uiState: TransactionUiState,
    onBack: () -> Unit,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("거래내역") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "뒤로가기",
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onRefresh) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "새로고침",
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        when (uiState) {
            TransactionUiState.Loading -> LoadingContent(
                modifier = Modifier.padding(innerPadding),
            )

            is TransactionUiState.Error -> ErrorContent(
                message = uiState.message,
                onRetry = onRefresh,
                modifier = Modifier.padding(innerPadding),
            )

            is TransactionUiState.Empty -> EmptyContent(
                message = "${account.name}의 거래내역이 없습니다.",
                modifier = Modifier.padding(innerPadding),
            )

            is TransactionUiState.Content -> TransactionContent(
                account = account,
                transactions = uiState.transactions,
                contentPadding = innerPadding,
            )
        }
    }
}

@Composable
private fun TransactionContent(
    account: Account,
    transactions: List<Transaction>,
    contentPadding: PaddingValues,
) {
    LazyColumn(
        contentPadding = PaddingValues(
            start = 20.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            end = 20.dp,
            bottom = contentPadding.calculateBottomPadding() + 16.dp,
        ),
    ) {
        item {
            Text(
                text = account.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "${currencyFormatter.format(account.balance)}원",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp, bottom = 20.dp),
            )
        }
        items(
            items = transactions,
            key = { it.id },
        ) { transaction ->
            TransactionRow(transaction = transaction)
            HorizontalDivider()
        }
    }
}

@Composable
private fun TransactionRow(
    transaction: Transaction,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier.weight(1f),
        ) {
            Text(
                text = transaction.title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = transaction.occurredAt.format(dateFormatter),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Text(
            text = transaction.displayAmount(),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = transaction.amountColor(),
        )
    }
}

private fun Transaction.displayAmount(): String {
    val prefix = when (type) {
        TransactionType.Deposit -> "+"
        TransactionType.Withdrawal -> "-"
    }
    return "$prefix${currencyFormatter.format(amount)}원"
}

private fun Transaction.amountColor(): Color = when (type) {
    TransactionType.Deposit -> Color(0xFF007AFF)
    TransactionType.Withdrawal -> Color(0xFFD32F2F)
}

private val currencyFormatter = NumberFormat.getNumberInstance(Locale.KOREA)
private val dateFormatter = DateTimeFormatter.ofPattern("M월 d일 HH:mm")
