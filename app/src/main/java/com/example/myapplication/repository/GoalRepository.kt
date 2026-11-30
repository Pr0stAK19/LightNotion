package com.example.myapplication.repository

import com.example.myapplication.data.Goal
import com.example.myapplication.data.GoalDao
import kotlinx.coroutines.flow.Flow

class GoalRepository(private val goalDao: GoalDao) {
    val allGoals: Flow<List<Goal>> = goalDao.getAllGoals()
    suspend fun insert(goal: Goal): Long = goalDao.insertGoal(goal)
    suspend fun update(goal: Goal) = goalDao.updateGoal(goal)
    suspend fun delete(goal: Goal) = goalDao.deleteGoal(goal)
    suspend fun updateProgress(id: Long, value: Double) = goalDao.updateProgress(id, value)
}