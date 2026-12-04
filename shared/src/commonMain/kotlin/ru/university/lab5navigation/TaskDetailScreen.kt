package ru.university.lab5navigation

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskDetailScreen(task: Task?, onBack: (Boolean?) -> Unit) {

    Scaffold(
        topBar = { TopAppBar(title = { Text("Детали") }) }
    ) { padding ->
        if (task == null) {
            Box(
               modifier = Modifier
                   .padding(padding)
                   .fillMaxSize(),
               contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Задача не найдена")
                    OutlinedButton(onClick = { onBack(null) }) {
                        Text("Назад")
                    }
                }
            }
        } else {
            var isCompleted by rememberSaveable(task.id) { mutableStateOf(task.isCompleted) }

            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(task.title, style = MaterialTheme.typography.headlineMedium)
                Text("Статус: ${ if (isCompleted) "Выполнено" else "В процессе" }")
                Button(onClick = { isCompleted = !isCompleted }) {
                    Text(
                        if (isCompleted) "Отметить как невыполненную"
                        else "Отметить как выполненную"
                    )
                }
                OutlinedButton(onClick = { onBack(isCompleted) }) {
                    Text("Назад")
                }
            }
        }
    }
}
