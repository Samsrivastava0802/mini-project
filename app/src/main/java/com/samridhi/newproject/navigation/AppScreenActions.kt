package com.samridhi.newproject.navigation

sealed class OnBoardingActions{
    data object OpenLoginScreen : OnBoardingActions()
    data object OpenSignUpScreen : OnBoardingActions()
    data object OpenHomeScreen : OnBoardingActions()
}
sealed class HomeScreenActions{
    data object OpenDescriptionScreen : HomeScreenActions()
}

sealed class LoginScreenActions{
    data object OnBack : LoginScreenActions()
    data object HomeScreen : LoginScreenActions()
}

sealed class SignupScreenActions{
    data object OnBack : SignupScreenActions()
    data object HomeScreen : SignupScreenActions()
}
sealed class DescriptionScreenActions{
    data object OnBack : DescriptionScreenActions()
    data object HomeScreen : DescriptionScreenActions()
}