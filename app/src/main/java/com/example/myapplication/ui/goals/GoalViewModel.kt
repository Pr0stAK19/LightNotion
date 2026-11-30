package com.example.myapplication.ui.goals

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.MyApplication
import com.example.myapplication.data.Goal
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GoalViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = (application as MyApplication).goalRepository

    val goals: StateFlow<List<Goal>> = repository.allGoals.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )

    fun addGoal(title: String, desc: String, target: Double, unit: String, deadline: Long?) {
        viewModelScope.launch {
            repository.insert(
                Goal(
                    title = title.trim(),
                    description = desc.trim(),
                    targetValue = target,
                    unit = unit.trim(),
                    deadline = deadline
                )
            )
        }
    }

    fun updateProgress(goal: Goal, delta: Double) {
        viewModelScope.launch {
            val newValue = (goal.currentValue + delta).coerceAtLeast(0.0)
            repository.updateProgress(goal.id, newValue)
        }
    }

    fun deleteGoal(goal: Goal) {
        viewModelScope.launch { repository.delete(goal) }
    }
}