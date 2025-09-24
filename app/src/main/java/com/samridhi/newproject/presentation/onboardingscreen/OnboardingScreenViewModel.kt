package com.samridhi.newproject.presentation.onboardingscreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class OnboardingScreenViewModel @Inject constructor() : ViewModel() {

    var uiState by mutableStateOf(OnboardingScreenUiState())
        private set

    var uiSideEffect by mutableStateOf<OnboardingUiSideEffect>(
        OnboardingUiSideEffect.NoEffect
    )

    fun onEvent(event : OnboardingUiEvent){
       when(event){
           OnboardingUiEvent.CreateAccount -> {
               uiSideEffect = OnboardingUiSideEffect.OpenCreateAccountScreen
           }
           OnboardingUiEvent.LogIn -> {
            uiSideEffect = OnboardingUiSideEffect.OpenLogInScreen
           }
       }
    }

    fun resetSideEffects() {
        uiSideEffect = OnboardingUiSideEffect.NoEffect
    }
}

data class OnboardingScreenUiState(
    val createAccount : String = "",
    val logIn : String = ""
)

sealed class OnboardingUiEvent{
    data object CreateAccount : OnboardingUiEvent()
    data object LogIn : OnboardingUiEvent()
}

sealed class OnboardingUiSideEffect {
    data object NoEffect : OnboardingUiSideEffect()
    data object OpenCreateAccountScreen : OnboardingUiSideEffect()
    data object OpenLogInScreen : OnboardingUiSideEffect()
}