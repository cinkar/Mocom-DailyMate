package com.example.dailymate

sealed class Screen(val route: String) {

    object Tasks : Screen("tasks")
    object Calendar : Screen("calendar")
    object Lists : Screen("lists")
    object Mine : Screen("mine")
    object AddEditTask : Screen("add_edit_task")

    object TaskDetail : Screen("task_detail/{taskId}") {
        fun createRoute(taskId: Int): String {
            return "task_detail/$taskId"
        }
    }
}

