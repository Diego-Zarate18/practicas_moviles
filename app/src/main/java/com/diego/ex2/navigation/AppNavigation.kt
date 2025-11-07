package com.diego.ex2.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.diego.ex2.screens.ChangeMode
import com.diego.ex2.screens.Dashboard
import com.diego.ex2.screens.NewUser
import com.diego.ex2.screens.User
import com.diego.ex2.viewModel.UserViewModel


@Composable
fun AppNavigation(viewModel: UserViewModel){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreen.Dashboard.route){
        composable(route = AppScreen.Dashboard.route){
            Dashboard(navController)
        }
        composable(route = AppScreen.ChangeMode.route){
            ChangeMode(navController)
        }
        composable(route = AppScreen.User.route){
            User(navController, viewModel)
        }
        composable(route = AppScreen.NewUser.route){
            NewUser(navController, viewModel)
        }
    }
}