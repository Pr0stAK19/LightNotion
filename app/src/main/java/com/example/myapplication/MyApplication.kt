package com.example.myapplication

import android.app.Application
import com.example.myapplication.data.AppDatabase
import com.example.myapplication.repository.*

class MyApplication : Application() {
    private val db by lazy { AppDatabase.getDatabase(this) }
    val taskRepository by lazy { TaskRepository(db.taskDao()) }
    val financeRepository by lazy { FinanceRepository(db.transactionDao()) }
    val goalRepository by lazy { GoalRepository(db.goalDao()) }
    val noteRepository by lazy { NoteRepository(db.noteDao()) }
}