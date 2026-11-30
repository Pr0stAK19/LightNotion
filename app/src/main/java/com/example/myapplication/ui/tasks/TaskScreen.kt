package com.example.myapplication.ui.tasks

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.data.Task

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(viewModel: TaskViewModel) {
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }
    var taskToDelete by remember { mutableStateOf<Task?>(null) }

    Scaffold(
            floatingActionButton = {
                    FloatingActionButton(onClick = { showDialog = true }) {
                    Icon(Icons.Filled.Add, contentDescription = "Добавить")
            }
            }
    ) { padding ->
        if (tasks.isEmpty()) {
            Box(
                    modifier = Modifier
                            .fillMaxSize()
                            .padding(padding),
                    contentAlignment = Alignment.Center
            ) {
                Text("Пока нет задач. Нажмите + чтобы добавить.")
            }
        } else {
            LazyColumn(
                    modifier = Modifier
                            .fillMaxSize()
                            .padding(padding),
                    contentPadding = PaddingValues(8.dp)
            ) {
                items(tasks, key = { it.id }) { task ->
                        TaskItem(
                                task = task,
                                onToggle = { viewModel.toggleDone(task) },
                                onDelete = { taskToDelete = task })
                    HorizontalDivider()
                }
            }
        }

        if (showDialog) {
            AddEditTaskDialog(
                    onDismiss = { showDialog = false },
                    onConfirm = { title, desc, priority, category, dueDate ->
                            viewModel.addTask(title, desc, priority, category, dueDate)
                            showDialog = false
                    }
            )
        }

    }
    if (taskToDelete != null) {
        com.example.myapplication.ui.components.ConfirmDeleteDialog(
            onDismiss = { taskToDelete = null },
            onConfirm = { viewModel.deleteTask(taskToDelete!!) }
        )
    }
}

@Composable
fun TaskItem(
    task: Task,
    onToggle: () -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isDone,
            onCheckedChange = { onToggle() }
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = task.title,
                style = MaterialTheme.typography.bodyLarge,
                textDecoration = if (task.isDone) TextDecoration.LineThrough else TextDecoration.None
            )
            if (task.description.isNotBlank()) {
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = "${task.category}  •  ${priorityLabel(task.priority)}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
            task.dueDate?.let { millis ->
                val fmt = java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.getDefault())
                Text(
                    text = "Дедлайн: " + fmt.format(java.util.Date(millis)),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
        IconButton(onClick = onDelete) {
            Icon(Icons.Filled.Delete, contentDescription = "Удалить")
        }
    }
}

private fun priorityLabel(p: Int) = when (p) {
    2 -> "Срочно"
    1 -> "Важно"
    else -> "Обычная"
}