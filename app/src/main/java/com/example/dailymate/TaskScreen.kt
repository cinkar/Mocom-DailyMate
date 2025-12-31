package com.example.dailymate

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dailymate.data.Task
import com.example.dailymate.data.Priority

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(onTaskClick: (Int) -> Unit) {

    var selectedFilter by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }

    val tasks = remember {
        mutableStateListOf(
            Task(1, "Belajar Compose", Priority.HIGH, 0),
            Task(2, "Kerjakan tugas", Priority.MEDIUM, 0),
            Task(3, "Push ke GitHub", Priority.LOW, 0)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tasks") },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Sort, contentDescription = "Sort")
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.FilterList, contentDescription = "Filter")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Icon(Icons.Default.Add, contentDescription = "Add Task")
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(12.dp)
        ) {

            // FILTER CHIPS
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("All", "Not Done", "Done").forEach {
                    FilterChip(
                        selected = selectedFilter == it,
                        onClick = { selectedFilter = it },
                        label = { Text(it) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // TASK LIST
            LazyColumn {
                items(tasks) { task ->
                    TaskItem(
                        task = task,
                        onClick = {
                            onTaskClick(task.id)
                        },
                        onToggleDone = {
                            task.isDone = !task.isDone
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TaskItem(
    task: Task,
    onClick: () -> Unit,
    onToggleDone: () -> Unit
) {

    val priorityColor = when (task.priority) {
        Priority.HIGH -> Color.Red
        Priority.MEDIUM -> Color(0xFFFFA000)
        Priority.LOW -> Color.Green
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = task.isDone,
                onCheckedChange = { onToggleDone() }
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = task.title,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (task.isDone) "Done" else "Not Done",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Text(
                text = task.priority.name,
                color = Color.White,
                modifier = Modifier
                    .background(priorityColor)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )

            Icon(
                Icons.Default.Star,
                contentDescription = "Star",
                tint = if (task.isStarred) Color.Yellow else Color.Gray,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}
