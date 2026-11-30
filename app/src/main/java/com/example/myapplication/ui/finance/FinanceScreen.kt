package com.example.myapplication.ui.finance

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.data.Transaction

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinanceScreen(viewModel: FinanceViewModel) {
    val transactions by viewModel.transactions.collectAsStateWithLifecycle()
    val balance by viewModel.balance.collectAsStateWithLifecycle()
    val income by viewModel.totalIncome.collectAsStateWithLifecycle()
    val expense by viewModel.totalExpense.collectAsStateWithLifecycle()

    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Filled.Add, contentDescription = "Добавить")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Карточка баланса
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Баланс", style = MaterialTheme.typography.labelLarge)
                    Text(
                        text = formatMoney(balance),
                        style = MaterialTheme.typography.headlineMedium,
                        color = if (balance >= 0) Color(0xFF2E7D32) else Color(0xFFC62828)
                    )
                    Spacer(Modifier.height(8.dp))
                    Row {
                        Text("Доходы: ${formatMoney(income)}", color = Color(0xFF2E7D32))
                        Spacer(Modifier.width(16.dp))
                        Text("Расходы: ${formatMoney(expense)}", color = Color(0xFFC62828))
                    }
                }
            }

            if (transactions.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Пока нет операций. Нажмите + чтобы добавить.")
                }
            } else {
                LazyColumn(contentPadding = PaddingValues(8.dp)) {
                    items(transactions, key = { it.id }) { tr ->
                        TransactionItem(
                            transaction = tr,
                            onDelete = { viewModel.deleteTransaction(tr) }
                        )
                        HorizontalDivider()
                    }
                }
            }
        }

        if (showDialog) {
            AddEditTransactionDialog(
                onDismiss = { showDialog = false },
                onConfirm = { amount, category, isIncome, note ->
                    viewModel.addTransaction(amount, category, isIncome, note)
                    showDialog = false
                }
            )
        }
    }
}

@Composable
fun TransactionItem(transaction: Transaction, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(transaction.category, style = MaterialTheme.typography.bodyLarge)
            if (transaction.note.isNotBlank()) {
                Text(
                    transaction.note,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Text(
            text = (if (transaction.isIncome) "+" else "−") + formatMoney(transaction.amount),
            color = if (transaction.isIncome) Color(0xFF2E7D32) else Color(0xFFC62828),
            style = MaterialTheme.typography.bodyLarge
        )
        IconButton(onClick = onDelete) {
            Icon(Icons.Filled.Delete, contentDescription = "Удалить")
        }
    }
}

private fun formatMoney(value: Double): String = "%.2f ₽".format(value)