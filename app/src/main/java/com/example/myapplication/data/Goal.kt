package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "goals")
data class Goal(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val targetValue: Double,
    val currentValue: Double = 0.0,
    val unit: String = "",
    val deadline: Long? = null,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) {
    val progress: Float
        get() = if (targetValue <= 0.0) 0f
        else (currentValue / targetValue).toFloat().coerceIn(0f, 1f)
}