package ru.university.lab5navigation

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

internal const val EXTRA_TASK_ID = "task_id"
internal const val EXTRA_IS_COMPLETED = "is_completed"

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val task = intent.getStringExtra(EXTRA_TASK_ID)?.let(TaskRepository::getTask)

        setContent {
            TaskDetailScreen(task = task, onBack = { isCompleted ->
                if (task != null && isCompleted != null) {
                    val result = Intent()
                        .putExtra(EXTRA_TASK_ID, task.id)
                        .putExtra(EXTRA_IS_COMPLETED, isCompleted)
                    setResult(RESULT_OK, result)
                }
                finish()
            })
        }
    }
}
