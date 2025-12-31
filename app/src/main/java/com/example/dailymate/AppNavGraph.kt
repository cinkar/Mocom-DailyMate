package com.example.dailymate

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.dailymate.CalendarScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Tasks.route,
        modifier = modifier
    ) {

        composable(Screen.Tasks.route) {
            TaskScreen(
                onTaskClick = { taskId ->
                    navController.navigate(
                        Screen.TaskDetail.createRoute(taskId)
                    )
                }
            )
        }

        composable(Screen.Calendar.route) {
            CalendarScreen(
                onTaskClick = { taskId : Int ->
                    navController.navigate(
                        Screen.TaskDetail.createRoute(taskId)
                    )
                }
            )

        }

        composable(Screen.Lists.route) {
            CategoryScreen()
        }

        composable(Screen.Mine.route) {
            MineScreen()
        }

        composable(Screen.AddEditTask.route) {
            AddEditTaskScreen(
                onSave = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.TaskDetail.route,
            arguments = listOf(navArgument("taskId") { type = NavType.IntType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt("taskId") ?: 0

            TaskDetailScreen(
                taskId = taskId,
                onEdit = {
                    navController.navigate(Screen.AddEditTask.route)
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

    }
}

@Composable
fun TaskDetailScreen(
    taskId: Int,
    onEdit: () -> Unit,
    onBack: () -> Unit
) {
    // nanti pakai taskId di sini
}


@Composable
fun AddEditTaskScreen(onSave: () -> Unit) {
    TODO("Not yet implemented")
}

@Composable
fun MineScreen() {
    TODO("Not yet implemented")
}

@Composable
fun CategoryScreen() {
    TODO("Not yet implemented")
}

