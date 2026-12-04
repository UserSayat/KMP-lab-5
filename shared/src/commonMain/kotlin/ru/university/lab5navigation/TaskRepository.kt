package ru.university.lab5navigation

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

data class Task(
    val id: String,
    val title: String,
    val isCompleted: Boolean = false
)

object TaskRepository {
    val tasks: SnapshotStateList<Task> = mutableStateListOf(
        Task("1", "Купить молоко"),
        Task("2", "Сделать уроки"),
        Task("3", "Позвонить маме")
    )

    fun getTask(id: String): Task? = tasks.find { it.id == id }

    fun setCompleted(id: String, isCompleted: Boolean) {
        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) {
            tasks[index] = tasks[index].copy(isCompleted = isCompleted)
        }
    }
}
