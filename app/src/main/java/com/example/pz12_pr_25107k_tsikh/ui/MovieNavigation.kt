package com.example.pz12_pr_25107k_tsikh.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

// Типобезопасные маршруты: без аргументов — object, с аргументами — data class.
@Serializable
object HomeRoute

@Serializable
data class DetailRoute(val movieId: Int)

@Serializable
object FavoritesRoute

/**
 * Граф навигации приложения: каталог → детали фильма → избранное.
 * Системная кнопка «Назад» обрабатывается NavController автоматически.
 */
@Composable
fun MovieNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {
        composable<HomeRoute> {
            HomeScreen(
                onMovieClick = { movieId ->
                    navController.navigate(DetailRoute(movieId))
                },
                onFavoritesClick = {
                    navController.navigate(FavoritesRoute)
                }
            )
        }

        composable<DetailRoute> { backStackEntry ->
            val route: DetailRoute = backStackEntry.toRoute()
            DetailScreen(
                movieId = route.movieId,
                onBack = { navController.popBackStack() }
            )
        }

        composable<FavoritesRoute> {
            FavoritesScreen(
                onMovieClick = { movieId ->
                    navController.navigate(DetailRoute(movieId))
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
