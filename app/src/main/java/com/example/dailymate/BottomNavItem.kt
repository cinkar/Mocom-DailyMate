package com.example.dailymate

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val screen: Screen
)

val bottomNavItems = listOf(
    BottomNavItem("Tasks", Icons.Filled.List, Screen.Tasks),
    BottomNavItem("Calendar", Icons.Filled.CalendarMonth, Screen.Calendar),
    BottomNavItem("Lists", Icons.Filled.Category, Screen.Lists),
    BottomNavItem("Mine", Icons.Filled.Person, Screen.Mine)
)
