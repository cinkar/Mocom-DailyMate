package com.example.dailymate

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dailymate.data.Task
import com.example.dailymate.data.Priority

@Composable
fun CalendarScreen(
    onTaskClick: (Int) -> Unit
) {
    val tasks = remember {
        listOf(
            Task(10, "Meeting hari ini", Priority.HIGH, 0),
            Task(11, "Deadline besok", Priority.MEDIUM, 0)
        )
    }

    LazyColumn {
        items(tasks) { task ->
            Text(
                text = task.title,
                modifier = Modifier
                    .padding(16.dp)
                    .clickable {
                        onTaskClick(task.id)
                    }
            )
        }
    }
}
