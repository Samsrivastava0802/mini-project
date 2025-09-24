package com.samridhi.newproject.presentation.signupscreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samridhi.newproject.data.repositories.UserLocalRepositories
import com.samridhi.newproject.domain.CheckEmailAlreadyExists
import com.samridhi.newproject.domain.CheckUserNameAlreadyExists
import com.samridhi.newproject.domain.SaveLocalUserDataUseCase
import com.samridhi.newproject.domain.SaveUserDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignupScreenViewModel @Inject constructor(
    private val checkEmailAlreadyExists: CheckEmailAlreadyExists,
    private val checkUserNameAlreadyExists: CheckUserNameAlreadyExists,
    private val saveLocalUserDataUseCase: SaveLocalUserDataUseCase,
    private val saveUserDataUseCase: SaveUserDataUseCase
) : ViewModel() {

    var uiState by mutableStateOf(SignupUiState())
        private set

    var uiSideEffect by mutableStateOf<SignupUiSideEffect>(SignupUiSideEffect.NoEffect)
        private set

    fun onEvent(event: SignupUiEvent) {
        when (event) {
            is SignupUiEvent.OnUserNameChange -> {
                uiState = uiState.copy(
                    userNameTextField = event.userNameText,
                    userNameError = ""
                )
            }
            is SignupUiEvent.OnEmailChange -> {
                uiState = uiState.copy(
                    emailAddressTextField = event.emailAdText,
                    emailError = ""
                )
            }
            is SignupUiEvent.OnPasswordChange -> {
                uiState = uiState.copy(
                    newPasswordTextField = event.newPasswordText,
                    passwordError = ""
                )
            }
            is SignupUiEvent.OnConfirmPasswordChange -> {
                uiState = uiState.copy(
                    confirmPassword = event.confirmPassword,
                    passwordError = ""
                )
            }
            SignupUiEvent.SignUpButton -> {
                viewModelScope.launch {
                    val userNameExists = checkUserNameAlreadyExists(uiState.userNameTextField.text) == 1
                    val emailExists = checkEmailAlreadyExists(uiState.emailAddressTextField.text) == 1
                    val passwordMatch = uiState.newPasswordTextField.text == uiState.confirmPassword.text

                    uiState = uiState.copy(
                        userNameError = if (userNameExists) "Username already exists" else "",
                        emailError = if (emailExists) "Email already exists" else "",
                        passwordError = if (!passwordMatch) "Passwords do not match" else ""
                    )

                    if (!userNameExists && !emailExists && passwordMatch) {
                        saveUserDataUseCase(
                            uiState.emailAddressTextField.text,
                            uiState.userNameTextField.text,
                            uiState.newPasswordTextField.text
                        )

                        saveLocalUserDataUseCase(
                            uiState.emailAddressTextField.text,
                            UserLocalRepositories.USER_ID
                        )
                       uiSideEffect = SignupUiSideEffect.OpenHomeScreen
                    }
                }
            }
        }
    }

    fun resetSideEffects() {
        uiSideEffect = SignupUiSideEffect.NoEffect
    }
}

data class SignupUiState(
    val userNameTextField: TextFieldValue = TextFieldValue(),
    val emailAddressTextField: TextFieldValue = TextFieldValue(),
    val newPasswordTextField: TextFieldValue = TextFieldValue(),
    val confirmPassword: TextFieldValue = TextFieldValue(),
    val passwordError: String = "",
    val emailError: String = "",
    val userNameError: String = "",
) {
    fun isEnabled() = userNameTextField.text.isNotEmpty() &&
            emailAddressTextField.text.isNotEmpty() &&
            newPasswordTextField.text.isNotEmpty() &&
            confirmPassword.text.isNotEmpty()
}

sealed class SignupUiEvent {
    data class OnUserNameChange(val userNameText: TextFieldValue) : SignupUiEvent()
    data class OnEmailChange(val emailAdText: TextFieldValue) : SignupUiEvent()
    data class OnPasswordChange(val newPasswordText: TextFieldValue) : SignupUiEvent()
    data class OnConfirmPasswordChange(val confirmPassword: TextFieldValue) : SignupUiEvent()
    data object SignUpButton : SignupUiEvent()
}

sealed class SignupUiSideEffect {
    data object NoEffect : SignupUiSideEffect()
    data object OpenHomeScreen : SignupUiSideEffect()
}
