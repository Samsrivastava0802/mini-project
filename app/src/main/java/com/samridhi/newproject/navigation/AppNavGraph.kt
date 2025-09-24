package com.samridhi.newproject.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.samridhi.newproject.presentation.descriptionscreen.DescriptionScreen
import com.samridhi.newproject.presentation.homescreen.HomeScreen
import com.samridhi.newproject.presentation.loginscreen.LoginScreen
import com.samridhi.newproject.presentation.onboardingscreen.OnboardingScreen
import com.samridhi.newproject.presentation.signupscreen.SignupScreen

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
        composable(
            route = AppScreen.LoginScreen.route
        ) {
           LoginScreen(onActions = navActions::navigateFromLoginScreen)
        }

        composable(
            route = AppScreen.SignUpScreen.route
        ) {
            SignupScreen(onActions = navActions::navigateFromSignUpScreen)
        }

        composable(
            route = AppScreen.HomeScreen.route
        ) {
            HomeScreen(onActions = {
                navActions.navigateFromHomeScreen(it)
            })
        }
        composable(
            route = AppScreen.OnBoardingScreen.route
        ) {
          OnboardingScreen(onActions = navActions::navigateFromOnboardingScreen)
        }

        composable(
            route = AppScreen.DescriptionScreen.route
        ){
            DescriptionScreen(onActions = navActions::navigateFromDescriptionScreen)
        }
    }

}