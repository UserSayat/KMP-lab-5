package ru.university.lab5navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.coroutines.launch

@Composable
fun App() {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Box(Modifier.fillMaxSize()) {
        NavHost(navController = navController, startDestination = TaskListRoute) {
            composable<TaskListRoute> {
                TaskListScreen(onTaskClick = { id ->
                    navController.navigate(TaskDetailRoute(id))
                })
            }

            composable<TaskDetailRoute> { backStackEntry ->
                val route: TaskDetailRoute = backStackEntry.toRoute()
                TaskDetailScreen(
                    task = TaskRepository.getTask(route.taskId),
                    onBack = { isCompleted ->
                        if (isCompleted != null) {
                            TaskRepository.setCompleted(route.taskId, isCompleted)
                        }
                        navController.popBackStack()
                        if (isCompleted != null) {
                            val status = if (isCompleted) "Выполнено" else "В процессе"
                            scope.launch {
                                snackbarHostState.showSnackbar("Задача: ${route.taskId}, статус: $status")
                            }
                        }
                    }
                )
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 16.dp)
        )
    }
}
