package com.example.myapplication.ui.finance

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.MyApplication
import com.example.myapplication.data.Transaction
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FinanceViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as MyApplication).financeRepository

    val transactions: StateFlow<List<Transaction>> = repository.allTransactions
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    /** Баланс = доходы − расходы. */
    val balance: StateFlow<Double> = repository.allTransactions
        .map { list ->
            list.sumOf { if (it.isIncome) it.amount else -it.amount }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = 0.0
        )

    /** Суммарный доход. */
    val totalIncome: StateFlow<Double> = repository.allTransactions
        .map { list -> list.filter { it.isIncome }.sumOf { it.amount } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0.0)

    /** Суммарный расход. */
    val totalExpense: StateFlow<Double> = repository.allTransactions
        .map { list -> list.filter { !it.isIncome }.sumOf { it.amount } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0.0)

    fun addTransaction(amount: Double, category: String, isIncome: Boolean, note: String) {
        viewModelScope.launch {
            repository.insert(
                Transaction(
                    amount = amount,
                    category = category.trim().ifEmpty { "Прочее" },
                    isIncome = isIncome,
                    note = note.trim()
                )
            )
        }
    }

    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch { repository.delete(transaction) }
    }
}