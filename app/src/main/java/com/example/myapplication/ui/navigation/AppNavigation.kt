package com.example.myapplication.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.myapplication.ui.finance.FinanceScreen
import com.example.myapplication.ui.finance.FinanceViewModel
import com.example.myapplication.ui.goals.GoalScreen
import com.example.myapplication.ui.goals.GoalViewModel
import com.example.myapplication.ui.notes.NoteScreen
import com.example.myapplication.ui.notes.NoteViewModel
import com.example.myapplication.ui.tasks.TaskScreen
import com.example.myapplication.ui.tasks.TaskViewModel

sealed class Screen(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Tasks : Screen("tasks", "Задачи", Icons.Filled.CheckCircle)
    object Goals : Screen("goals", "Цели", Icons.Filled.Flag)
    object Finance : Screen("finance", "Финансы", Icons.Filled.AccountBalanceWallet)
    object Notes : Screen("notes", "Заметки", Icons.Filled.Note)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(onLogout: () -> Unit) {
    val navController = rememberNavController()
    val items = listOf(Screen.Tasks, Screen.Goals, Screen.Finance, Screen.Notes)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("LightNotion", style = MaterialTheme.typography.titleLarge) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                actions = {
                    IconButton(onClick = { /* Пока пустышка, можно открыть профиль */ }) {
                        Icon(Icons.Filled.Person, contentDescription = "Профиль")
                    }
                    IconButton(onClick = onLogout) {
                        Icon(Icons.Filled.ExitToApp, contentDescription = "Выйти")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Tasks.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Tasks.route) { TaskScreen(viewModel()) }
            composable(Screen.Goals.route) { GoalScreen(viewModel<GoalViewModel>()) }
            composable(Screen.Finance.route) { FinanceScreen(viewModel()) }
            composable(Screen.Notes.route) { NoteScreen(viewModel<NoteViewModel>()) }
        }
    }
}