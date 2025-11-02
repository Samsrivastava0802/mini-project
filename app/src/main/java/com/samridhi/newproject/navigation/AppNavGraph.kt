package com.samridhi.newproject.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost

@Composable
fun AppNavGraph(
    navController: NavHostController,
    startDestination: String,
    navActions: AppNavigationActions,
) {
    NavHost(
        startDestination = startDestination,
        navController = navController
    ) {

    }

}