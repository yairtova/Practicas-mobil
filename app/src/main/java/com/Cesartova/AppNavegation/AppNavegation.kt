package com.Cesartova.AppNavegation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.Cesartova.Screens.formulari
import com.Cesartova.Screens.colorPage
import com.Cesartova.Screens.content
import com.Cesartova.MainViewModel
import com.Cesartova.StoreDarkMode

@Composable
fun AppNavegation(
    darkModeStore: StoreDarkMode,
    darkMode: Boolean
) {
    val navController = rememberNavController()


    NavHost(
        navController = navController, startDestination = AppScreens.Content.route
    ) {
        composable(route = AppScreens.Content.route) {
            content(navController)
        }
        composable(route = AppScreens.Formulari.route) {
            val viewModel: MainViewModel = viewModel()
            formulari(navController, viewModel)
        }
        composable(route = AppScreens.ColorPage.route) {

            colorPage(
                navController, darkModeStore = darkModeStore,
                darkMode = darkMode
            )

        }
    }
}
