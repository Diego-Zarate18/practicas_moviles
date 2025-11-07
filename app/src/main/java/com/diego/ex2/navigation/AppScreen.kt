package com.diego.ex2.navigation

sealed class AppScreen(val route: String) {
    object Dashboard: AppScreen("dashboard")
    object ChangeMode: AppScreen("change_mode")
    object User: AppScreen("user")
    object NewUser: AppScreen("new_user")
}