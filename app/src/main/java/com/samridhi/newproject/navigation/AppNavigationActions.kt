package com.samridhi.newproject.navigation

import androidx.navigation.NavController

class AppNavigationActions(
    private val navController: NavController,
    private val onFinish: () -> Unit,
) {
    private fun back() {
        navController.popBackStack()
    }

    private fun finishActivity() {
        onFinish()
    }

    fun navigateFromOnboardingScreen(actions: OnBoardingActions) {
        when (actions) {
            OnBoardingActions.OpenHomeScreen -> {
                navController.navigate(AppScreen.HomeScreen.name)
            }

            OnBoardingActions.OpenLoginScreen -> {
                navController.navigate(AppScreen.LoginScreen.name)
            }

            OnBoardingActions.OpenSignUpScreen -> {
                navController.navigate(AppScreen.SignUpScreen.name)
            }
        }
    }


    fun navigateFromLoginScreen(actions: LoginScreenActions) {
        when (actions) {
            LoginScreenActions.HomeScreen -> {
                navController.navigate(AppScreen.HomeScreen.name)
            }

            LoginScreenActions.OnBack -> {
                back()
            }
        }
    }

    fun navigateFromSignUpScreen(actions: SignupScreenActions) {
        when (actions) {
            SignupScreenActions.HomeScreen -> {
                navController.navigate(AppScreen.HomeScreen.name)
            }

            SignupScreenActions.OnBack -> {
                back()
            }
        }
    }

    fun navigateFromDescriptionScreen(actions: DescriptionScreenActions) {
        when (actions) {
            DescriptionScreenActions.OnBack -> {
                back()
            }

            DescriptionScreenActions.HomeScreen -> {
               navController.navigate(AppScreen.HomeScreen.route)
            }
        }
    }

    fun navigateFromHomeScreen(actions: HomeScreenActions) {
        when (actions) {
            HomeScreenActions.OpenDescriptionScreen -> {
                navController.navigate(AppScreen.DescriptionScreen.route)
            }

        }
    }
}