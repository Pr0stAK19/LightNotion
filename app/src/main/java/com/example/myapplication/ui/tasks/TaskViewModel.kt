package com.example.myapplication.ui.tasks

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.MyApplication
import com.example.myapplication.data.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as MyApplication).taskRepository

    /** Все задачи. UI подписывается на этот StateFlow. */
    val tasks: StateFlow<List<Task>> = repository.allTasks
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun addTask(
        title: String,
        description: String,
        priority: Int,
        category: String,
        dueDate: Long?
    ) {
        viewModelScope.launch {
            repository.insert(
                Task(
                    title = title.trim(),
                    description = description.trim(),
                    priority = priority,
                    category = category.trim().ifEmpty { "Личное" },
                    dueDate = dueDate
                )
            )
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch { repository.update(task) }
    }

    fun toggleDone(task: Task) {
        viewModelScope.launch {
            repository.setDone(task.id, !task.isDone)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch { repository.delete(task) }
    }
}