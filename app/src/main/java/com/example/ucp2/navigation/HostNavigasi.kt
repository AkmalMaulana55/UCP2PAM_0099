package com.example.ucp2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ucp2.view.*

object Rute {
    const val LOGIN = "login"
    const val HOME = "home"
    const val ENTRY = "entry"
    const val DETAIL = "detail/{id}"
    const val EDIT = "edit/{id}"
}

@Composable
fun HostNavigasi(startDestination: String) {
    val nav = rememberNavController()
    val idArg = listOf(navArgument("id") { type = NavType.IntType })

    NavHost(navController = nav, startDestination = startDestination) {

        composable(Rute.LOGIN) {
            LoginScreen(onLoginSuccess = {
                nav.navigate(Rute.HOME) { popUpTo(Rute.LOGIN) { inclusive = true } }
            })
        }

        composable(Rute.HOME) {
            HomeScreen(
                navigateToEntry = { nav.navigate(Rute.ENTRY) },
                navigateToDetail = { nav.navigate("detail/$it") },
                onLogout = { nav.navigate(Rute.LOGIN) { popUpTo(0) } }
            )
        }

        composable(Rute.ENTRY) {
            EntryScreen(navigateBack = { nav.popBackStack() })
        }

        composable(Rute.DETAIL, arguments = idArg) { entry ->
            val id = entry.arguments?.getInt("id") ?: 0
            DetailScreen(
                navigateBack = { nav.popBackStack() },
                navigateToEdit = { nav.navigate("edit/$id") }
            )
        }

        composable(Rute.EDIT, arguments = idArg) {
            EditScreen(navigateBack = { nav.popBackStack() })
        }
    }
}