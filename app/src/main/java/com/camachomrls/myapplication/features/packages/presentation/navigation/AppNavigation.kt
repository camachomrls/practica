package com.camachomrls.myapplication.features.packages.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.camachomrls.myapplication.features.packages.di.PackagesProvider
import com.camachomrls.myapplication.features.packages.presentation.screens.PackageDetailsScreen
import com.camachomrls.myapplication.features.packages.presentation.screens.PackageFormScreen
import com.camachomrls.myapplication.features.packages.presentation.screens.PackagesScreen
import com.camachomrls.myapplication.features.packages.presentation.viewModels.PackagesViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val provider = PackagesProvider()

    val viewModel: PackagesViewModel = viewModel(
        factory = provider.packagesViewModelFactory
    )

    NavHost(
        navController = navController,
        startDestination = AppScreens.PackagesListScreen.route
    ) {

        composable(route = AppScreens.PackagesListScreen.route) {
            PackagesScreen(
                viewModel = viewModel,
                onNavigateToAdd = {
                    navController.navigate(AppScreens.PackageFormScreen.createRoute(null))
                },
                onNavigateToDetails = { id ->
                    navController.navigate(AppScreens.PackageDetailsScreen.createRoute(id))
                }
            )
        }

        composable(
            route = AppScreens.PackageFormScreen.route,
            arguments = listOf(navArgument("packageId") { type = NavType.IntType })
        ) { backStackEntry ->
            val packageId = backStackEntry.arguments?.getInt("packageId")
            val idParaEditar = if (packageId != -1) packageId else null

            PackageFormScreen(
                packageId = idParaEditar,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(
            route = AppScreens.PackageDetailsScreen.route,
            arguments = listOf(navArgument("packageId") { type = NavType.IntType })
        ) { backStackEntry ->
            val packageId = backStackEntry.arguments?.getInt("packageId") ?: return@composable

            PackageDetailsScreen(
                packageId = packageId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEdit = { id ->
                    navController.navigate(AppScreens.PackageFormScreen.createRoute(id))
                }
            )
        }
    }
}