package com.example.myapplication

import com.example.myapplication.data.Task
import com.example.myapplication.data.Transaction
import org.junit.Assert.assertEquals
import org.junit.Test

class LogicTest {

    @Test
    fun testBalanceCalculation() {
        val transactions = listOf(
            Transaction(amount = 1000.0, category = "Зарплата", isIncome = true),
            Transaction(amount = 300.0, category = "Продукты", isIncome = false),
            Transaction(amount = 200.0, category = "Транспорт", isIncome = false)
        )

        val balance = transactions.sumOf { if (it.isIncome) it.amount else -it.amount }

        assertEquals(500.0, balance, 0.01)
    }

    @Test
    fun testGoalProgress() {
        val goal = com.example.myapplication.data.Goal(
            title = "Прочитать книги",
            targetValue = 10.0,
            currentValue = 4.0
        )

        assertEquals(0.4f, goal.progress, 0.01f)
    }
}