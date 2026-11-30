package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val title: String,
    val description: String = "",
    val isDone: Boolean = false,

    /** 0 = обычная, 1 = важно, 2 = срочно */
    val priority: Int = 0,

    /** Категория задачи: "Работа", "Личное", "Учёба" и т.д. */
    val category: String = "Личное",

    val createdAt: Long = System.currentTimeMillis(),

    /** Дата дедлайна, может быть null */
    val dueDate: Long? = null
)