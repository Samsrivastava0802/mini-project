package com.samridhi.newproject.navigation

sealed class AppScreen(val name : String, val route : String){
   data object LoginScreen : AppScreen("login", "login")
    data object SignUpScreen : AppScreen("signup", "signup")
    data object HomeScreen : AppScreen("home", "home")
    data object OnBoardingScreen : AppScreen("onboarding", "onboarding")
    data object DescriptionScreen : AppScreen("description", "description")
}