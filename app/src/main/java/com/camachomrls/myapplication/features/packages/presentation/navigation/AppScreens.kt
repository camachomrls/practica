package com.camachomrls.myapplication.features.packages.presentation.navigation

sealed class AppScreens(val route: String) {
    object PackagesListScreen : AppScreens("packages_list")

    object PackageFormScreen : AppScreens("package_form/{packageId}") {
        fun createRoute(packageId: Int?) = "package_form/${packageId ?: -1}"
    }

    object PackageDetailsScreen : AppScreens("package_details/{packageId}") {
        fun createRoute(packageId: Int) = "package_details/$packageId"
    }
}