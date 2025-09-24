package com.samridhi.newproject.presentation.signupscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.samridhi.newproject.navigation.SignupScreenActions
import com.samridhi.newproject.ui.theme.darkBlack
import com.samridhi.newproject.ui.theme.ht2
import com.samridhi.newproject.ui.theme.red

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignupScreen(
    viewModel: SignupScreenViewModel = hiltViewModel(),
    onActions: (SignupScreenActions) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Log in",
                        style = MaterialTheme.typography.ht2.copy(
                            fontSize = 20.sp, color = darkBlack

                        )
                    )
                }
            )
        }
    ) { innerPadding ->
        SignupScreenContext(
            modifier = Modifier.padding(innerPadding),
            uiState = viewModel.uiState,
            onEvent = viewModel::onEvent
        )
    }

    LaunchedEffect(key1 = viewModel.uiSideEffect) {
        handleSideEffect(
            onAction = onActions,
            effect = viewModel.uiSideEffect
        )
        viewModel.resetSideEffects()
    }
}

@Composable
fun SignupScreenContext(
    modifier: Modifier = Modifier,
    uiState: SignupUiState,
    onEvent: (SignupUiEvent) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = uiState.userNameTextField,
            onValueChange = {
                onEvent(SignupUiEvent.OnUserNameChange(it))
            },
            label = { Text("User name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.size(16.dp))
        if (uiState.userNameError.isNotEmpty()) {
            Text(uiState.userNameError, color = red, fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.size(16.dp))
        TextField(
            value = uiState.emailAddressTextField,
            onValueChange = {
                onEvent(SignupUiEvent.OnEmailChange(it))
            },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.size(16.dp))
        if (uiState.emailError.isNotEmpty()) {
            Text(uiState.emailError, color = red, fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.size(16.dp))
        TextField(
            value = uiState.newPasswordTextField,
            onValueChange = {
                onEvent(SignupUiEvent.OnPasswordChange(it))
            },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.size(16.dp))
        TextField(
            value = uiState.confirmPassword,
            onValueChange = {
                onEvent(SignupUiEvent.OnConfirmPasswordChange(it))
            },
            label = { Text("Conform password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            trailingIcon = {

            }
        )
        Spacer(modifier = Modifier.size(20.dp))
        Text(
            modifier = Modifier
                .align(Alignment.Start)
                .padding(start = 4.dp, top = 4.dp),
            text = uiState.passwordError,
            style = MaterialTheme.typography.ht2.copy(
                fontSize = 14.sp, color = red

            )
        )
        Spacer(modifier = Modifier.size(26.dp))
        Button(
            onClick = {
                onEvent(SignupUiEvent.SignUpButton)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(25.dp),
            enabled = uiState.isEnabled()
        ) {
            Text("Sign Up", fontSize = 18.sp)
        }

    }
}

fun handleSideEffect(
    onAction: (SignupScreenActions) -> Unit,
    effect: SignupUiSideEffect,
) {
    when (effect) {
        SignupUiSideEffect.NoEffect -> {}

        SignupUiSideEffect.OpenHomeScreen -> {
            onAction(SignupScreenActions.HomeScreen)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview3(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        SignupScreenContext(
            uiState = SignupUiState(),
            onEvent = {}
        )
    }
}
