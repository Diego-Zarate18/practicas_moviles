package com.diego.examen3.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.diego.examen3.data.model.CharacterEntity
import com.diego.examen3.viewmodel.MainViewModel
import com.diego.examen3.views.DetailsView
import com.diego.examen3.views.FavoriteView
import com.diego.examen3.views.HomeView
import com.diego.examen3.views.SearchView

@Composable
fun NavManager(viewModel: MainViewModel) {

    val navController = rememberNavController()
    var selectedCharacter by remember { mutableStateOf<CharacterEntity?>(null) }

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeView(
                viewModel = viewModel,
                onCharacterClick = { char ->
                    selectedCharacter = char
                    navController.navigate("details")
                },
                onFavoritesClick = {
                    navController.navigate("favorites")
                },
                onSearchClick = {
                    navController.navigate("search")
                }
            )
        }

        composable("search") {
            SearchView(
                viewModel = viewModel,
                onCharacterClick = { char ->
                    selectedCharacter = char
                    navController.navigate("details")
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("details") {
            val data = selectedCharacter

            if (data != null) {
                DetailsView(
                    viewModel = viewModel,
                    character = data,
                    onBack = { navController.popBackStack() }
                )
            }
        }

        composable("favorites") {
            FavoriteView(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onCharacterClick = { char ->
                    selectedCharacter = char
                    navController.navigate("details")
                }
            )
        }
    }
}