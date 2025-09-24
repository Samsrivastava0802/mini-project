package com.samridhi.newproject.presentation.loginscreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.samridhi.newproject.navigation.LoginScreenActions
import com.samridhi.newproject.ui.theme.darkBlack
import com.samridhi.newproject.ui.theme.ht2
import com.samridhi.newproject.ui.theme.purple

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: LoginScreenViewModel = hiltViewModel(),
    onActions: (LoginScreenActions) -> Unit,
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
        LoginScreenContext(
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
fun LoginScreenContext(
    modifier: Modifier = Modifier,
    uiState: LoginScreenUiState,
    onEvent : (LoginUiEvent) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = uiState.emailTextField,
            onValueChange = {
                onEvent(LoginUiEvent.OnEmailChange(it))
            },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        if (uiState.userNotExists.isNotEmpty()) {
            Text(
                text = uiState.userNotExists,
                color = Color.Red,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(start = 16.dp, top = 4.dp)
            )
        }
        Spacer(modifier = Modifier.size(16.dp))

        TextField(
            value = uiState.passwordTextField,
            onValueChange = {
                onEvent(LoginUiEvent.OnPasswordChange(it))
            },
            label = { Text("password") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        if (uiState.passwordError.isNotEmpty()) {
            Text(
                text = uiState.passwordError,
                color = Color.Red,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(start = 16.dp, top = 4.dp)
            )
        }
        Spacer(modifier = Modifier.size(16.dp))
        Text(
            modifier = Modifier
                .align(Alignment.Start)
                .clickable { },
            text = "Forgot password?",
            color = purple,
            style = MaterialTheme.typography.bodyMedium,
        )
        Spacer(modifier = Modifier.size(50.dp))
        Button(
            onClick = {
               onEvent(LoginUiEvent.LogInButton )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E3EF2)),
            shape = RoundedCornerShape(50),
            enabled = uiState.isEnabled()
        ) {
            Text("Log in")
        }

    }

}

fun handleSideEffect(
    onAction: (LoginScreenActions) -> Unit,
    effect: LoginUiSideEffect,
) {
    when (effect) {
        LoginUiSideEffect.NoEffect ->{}

        LoginUiSideEffect.OpenForgetPassword -> {}

        LoginUiSideEffect.OpenHomeScreen -> {
            onAction(LoginScreenActions.HomeScreen)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview2() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        LoginScreenContext(
            uiState = LoginScreenUiState(),
            onEvent = {}
        )
    }
}