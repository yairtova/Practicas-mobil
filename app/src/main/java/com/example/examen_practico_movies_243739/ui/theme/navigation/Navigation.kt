package com.example.examen_practico_movies_243739.ui.theme.navigation

import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.examen_practico_movies_243739.ui.theme.screens.*
import com.example.examen_practico_movies_243739.ui.theme.viewmodel.MovieViewModel

@Composable
fun AppNavigation(navController: NavHostController) {
    val viewModel: MovieViewModel = hiltViewModel()
    val movies by viewModel.movies.collectAsState()
    val selectedMovie by viewModel.selectedMovie.collectAsState()
    val favorites by viewModel.favorites.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    NavHost(navController = navController, startDestination = "loading") {
        composable("loading") {
            LoadingScreen(
                onLoadingComplete = {
                    navController.navigate("home") {
                        popUpTo("loading") { inclusive = true }
                    }
                }
            )
        }

        composable("home") {
            HomeScreen(
                movies = movies,
                isLoading = isLoading,
                onSearchQuery = { viewModel.searchMovies(it) },
                onMovieClick = { movieId ->
                    navController.navigate("details/$movieId")
                },
                onFavoritesClick = {
                    navController.navigate("favorites")
                }
            )
        }

        composable(
            route = "details/{movieId}",
            arguments = listOf(navArgument("movieId") { type = NavType.IntType })
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId") ?: 0

            LaunchedEffect(movieId) {
                viewModel.loadMovieDetails(movieId)
            }

            MovieDetailsScreen(
                movie = selectedMovie,
                onBackClick = { navController.popBackStack() },
                onToggleFavorite = {
                    selectedMovie?.let { viewModel.toggleFavorite(it) }
                }
            )
        }

        composable("favorites") {
            FavoritesScreen(
                favorites = favorites,
                onBackClick = { navController.popBackStack() },
                onMovieClick = { movieId ->
                    navController.navigate("details/$movieId")
                },
                onRemoveFavorite = { movie ->
                    viewModel.removeFromFavorites(movie)
                }
            )
        }
    }
}