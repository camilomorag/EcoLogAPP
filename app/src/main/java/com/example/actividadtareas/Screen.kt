package com.example.actividadtareas

sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object AddTask : Screen("add_task_screen")
}