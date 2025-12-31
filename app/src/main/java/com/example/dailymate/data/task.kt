package com.example.dailymate.data

data class Task(
    val id: Int,
    val title: String,
    val priority: Priority,
    val dueDate: Long,
    var isDone: Boolean = false,
    var isStarred: Boolean = false
)

enum class Priority {
    HIGH, MEDIUM, LOW
}
