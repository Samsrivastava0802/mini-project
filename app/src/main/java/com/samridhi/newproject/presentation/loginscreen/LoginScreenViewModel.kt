package com.samridhi.newproject.presentation.loginscreen

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samridhi.newproject.data.repositories.UserLocalRepositories.Companion.USER_ID
import com.samridhi.newproject.domain.CheckForEmailAndPasswordExists
import com.samridhi.newproject.domain.GetUserLocalDataUseCase
import com.samridhi.newproject.domain.SaveLocalUserDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginScreenViewModel @Inject constructor(
    private val checkForEmailAndPasswordExists: CheckForEmailAndPasswordExists,
    private val getUserLocalDataUseCase: GetUserLocalDataUseCase,
    private val saveLocalUserDataUseCase: SaveLocalUserDataUseCase,
) : ViewModel() {

    var uiState by mutableStateOf(LoginScreenUiState())
        private set

    var uiSideEffect by mutableStateOf<LoginUiSideEffect>(
        LoginUiSideEffect.NoEffect
    )

    fun onEvent(event: LoginUiEvent) {
        when (event) {
            LoginUiEvent.ForgetPassword -> {

            }

            LoginUiEvent.LogInButton -> {
                viewModelScope.launch {
                    val email = uiState.emailTextField.text
                    val password = uiState.passwordTextField.text
                    val userEntity = checkForEmailAndPasswordExists.checkEmailAndPassword(email)
                    Log.d("uyyy22", "onEvent: $userEntity")
                    userEntity?.let {
                        if (userEntity.email == email && userEntity.password == password) {
                            saveLocalUserDataUseCase.invoke(
                                uiState.emailTextField.text,
                                USER_ID
                            )
                            uiSideEffect = LoginUiSideEffect.OpenHomeScreen
                        }

//                        else if (userEntity.email != email) {
////                            uiState = uiState.copy(emailError = "Email not found")
//                        }
                        else {
                            // userEntity.password != password
                            uiState = uiState.copy(passwordError = "Incorrect password")
                        }
                    } ?: run {
                        uiState = uiState.copy(userNotExists = "No users exists ")
                    }


//                    getUserLocalDataUseCase.invoke(USER_ID)
//                        .collect { savedEmail ->
//                            if (savedEmail != email) {
//                                uiState = uiState.copy(emailError = "Email not found")
//                            } else {
//                                val isCorrectUser =
//                                    checkForEmailAndPasswordExists.checkEmailAndPassword(email)
//                                if (!isCorrectUser) {
//                                    uiState = uiState.copy(passwordError = "Incorrect password")
//                                } else {
//                                    saveLocalUserDataUseCase.invoke(
//                                        uiState.emailTextField.text,
//                                        USER_ID
//                                    )
//                                    uiSideEffect = LoginUiSideEffect.OpenHomeScreen
//                                }
//                            }
//                        }
                }
            }


            is LoginUiEvent.OnEmailChange -> {
                uiState = uiState.copy(
                    emailTextField = event.emailText,
                    userNotExists = ""
                )
            }

            is LoginUiEvent.OnPasswordChange -> {
                uiState = uiState.copy(
                    passwordTextField = event.passwordText,
                    passwordError = ""
                )
            }
        }
    }

    fun resetSideEffects() {
        uiSideEffect = LoginUiSideEffect.NoEffect
    }

}


data class LoginScreenUiState(
    val emailTextField: TextFieldValue = TextFieldValue(),
    val passwordTextField: TextFieldValue = TextFieldValue(),
    val forgotPassword: String = "",
    val logIn: String = "",
    val passwordError: String = "",
    val userNotExists: String = "",
) {
    fun isEnabled() = emailTextField.text.isNotEmpty() && passwordTextField.text.isNotEmpty()
}

sealed class LoginUiEvent {
    data class OnEmailChange(val emailText: TextFieldValue) : LoginUiEvent()
    data class OnPasswordChange(val passwordText: TextFieldValue) : LoginUiEvent()
    data object ForgetPassword : LoginUiEvent()
    data object LogInButton : LoginUiEvent()
}

sealed class LoginUiSideEffect {
    data object NoEffect : LoginUiSideEffect()
    data object OpenHomeScreen : LoginUiSideEffect()
    data object OpenForgetPassword : LoginUiSideEffect()
}
