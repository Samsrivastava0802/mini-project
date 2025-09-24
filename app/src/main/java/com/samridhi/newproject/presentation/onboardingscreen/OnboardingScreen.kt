package com.samridhi.newproject.presentation.onboardingscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.samridhi.newproject.alias.AppDrawable
import com.samridhi.newproject.navigation.HomeScreenActions
import com.samridhi.newproject.navigation.OnBoardingActions
import com.samridhi.newproject.ui.theme.black
import com.samridhi.newproject.ui.theme.ht2
import com.samridhi.newproject.ui.theme.lightBlack
import com.samridhi.newproject.ui.theme.purple
import com.samridhi.newproject.ui.theme.subTitle

@Composable
fun OnboardingScreen(
    viewModel: OnboardingScreenViewModel = hiltViewModel(),
    onActions: (OnBoardingActions) -> Unit
) {

    OnboardingScreenContext(
        uiState = viewModel.uiState,
        onEvent = viewModel::onEvent
    )

    LaunchedEffect(key1 = viewModel.uiSideEffect) {
       handleSideEffect(
            onAction = onActions,
            effect = viewModel.uiSideEffect
        )
        viewModel.resetSideEffects()
    }
}


@Composable
fun OnboardingScreenContext(
    uiState: OnboardingScreenUiState,
    onEvent : (OnboardingUiEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier.padding(top = 70.dp),
            text = buildAnnotatedString {
                withStyle(
                    style = MaterialTheme.typography.subTitle.copy(
                        fontSize = 24.sp, color = purple
                    ).toSpanStyle()
                ) {
                    append("Note-Ta")
                }
                withStyle(
                    style = MaterialTheme.typography.ht2.copy(
                        fontSize = 24.sp, color = lightBlack
                    ).toSpanStyle()
                ) {
                    append("king App")
                }
            })
        Spacer(modifier = Modifier.size(24.dp))

        Image(
            modifier = Modifier.size(200.dp),
            painter = painterResource(AppDrawable.diary),
            contentDescription = ""
        )
        Spacer(modifier = Modifier.size(24.dp))
        Text(
            text = "Save and share notes",
            style = MaterialTheme.typography.ht2.copy(
                fontSize = 20.sp, color = lightBlack
            )
        )
        Spacer(modifier = Modifier.size(60.dp))
        Button(
            onClick = {
                onEvent(OnboardingUiEvent.CreateAccount)
            }
        ) {
            Text(
                text = "Create account"
            )
        }
        Spacer(modifier = Modifier.size(24.dp))
        Text(
            modifier = Modifier.clickable {
                onEvent(OnboardingUiEvent.LogIn)
            },
            text = buildAnnotatedString {
                withStyle(
                    style = MaterialTheme.typography.subTitle.copy(
                        fontSize = 14.sp, color = black
                    ).toSpanStyle()
                ) {
                    append("Have an account?")
                    append(" ")
                }
                withStyle(
                    style = MaterialTheme.typography.ht2.copy(
                        fontSize = 14.sp, color = purple
                    ).toSpanStyle()
                ) {
                    append("Log in")
                }
            })
    }
}

fun handleSideEffect(
    onAction: (OnBoardingActions) -> Unit,
    effect: OnboardingUiSideEffect,
) {
    when (effect) {
        OnboardingUiSideEffect.NoEffect -> {}

        OnboardingUiSideEffect.OpenCreateAccountScreen -> {
         onAction(OnBoardingActions.OpenSignUpScreen)
        }
        OnboardingUiSideEffect.OpenLogInScreen -> {
            onAction(OnBoardingActions.OpenLoginScreen)
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Preview() {
    Column(modifier = Modifier.fillMaxSize()) {
        OnboardingScreenContext(
            uiState = OnboardingScreenUiState(),
            onEvent = {}
        )
    }
}