package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    /** Сумма (в рублях, долларах — что угодно) */
    val amount: Double,

    /** Категория: "Еда", "Транспорт", "Зарплата" и т.д. */
    val category: String,

    /** true = доход, false = расход */
    val isIncome: Boolean,

    val note: String = "",

    val date: Long = System.currentTimeMillis()
)