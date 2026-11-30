package com.example.myapplication.repository

import com.example.myapplication.data.Transaction
import com.example.myapplication.data.TransactionDao
import kotlinx.coroutines.flow.Flow

class FinanceRepository(private val transactionDao: TransactionDao) {

    val allTransactions: Flow<List<Transaction>> = transactionDao.getAllTransactions()
    val expenses: Flow<List<Transaction>> = transactionDao.getExpenses()
    val incomes: Flow<List<Transaction>> = transactionDao.getIncomes()
    val totalExpenses: Flow<Double?> = transactionDao.getTotalExpenses()
    val totalIncomes: Flow<Double?> = transactionDao.getTotalIncomes()

    suspend fun insert(transaction: Transaction): Long =
        transactionDao.insertTransaction(transaction)

    suspend fun update(transaction: Transaction) =
        transactionDao.updateTransaction(transaction)

    suspend fun delete(transaction: Transaction) =
        transactionDao.deleteTransaction(transaction)

    suspend fun deleteById(id: Long) =
        transactionDao.deleteTransactionById(id)
}