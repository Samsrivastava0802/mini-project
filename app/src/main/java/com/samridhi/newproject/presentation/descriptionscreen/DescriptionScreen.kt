package com.samridhi.newproject.presentation.descriptionscreen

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
import com.samridhi.newproject.navigation.DescriptionScreenActions
import com.samridhi.newproject.ui.theme.darkBlack
import com.samridhi.newproject.ui.theme.ht2

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DescriptionScreen(
    viewModel: DescriptionScreenViewModel = hiltViewModel(),
    onActions: (DescriptionScreenActions) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Write here",
                        style = MaterialTheme.typography.ht2.copy(
                            fontSize = 20.sp, color = darkBlack

                        )
                    )
                }
            )
        }
    ) { innerPadding ->
        DescriptionScreenContext(
            modifier = Modifier.padding(innerPadding),
            uiState = viewModel.uiState,
            onEvent = viewModel::onEvent
        )
    }
    LaunchedEffect(key1 = viewModel.uiSideEffect) {
        handleSideEffect(
            onAction = {
                onActions(it)
            },
            effect = viewModel.uiSideEffect
        )
        viewModel.resetSideEffects()
    }
}

@Composable
fun DescriptionScreenContext(
    modifier: Modifier = Modifier,
    uiState: DescriptionScreenUiState,
    onEvent: (DescriptionScreenUiEvent) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = uiState.title,
            onValueChange = {
                onEvent(DescriptionScreenUiEvent.OnTitleChange(it))
            },
            label = { Text("title") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.size(16.dp))

        TextField(
            value = uiState.description,
            onValueChange = {
                onEvent(DescriptionScreenUiEvent.OnDescriptionChange(it))
            },
            label = { Text("description") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.size(16.dp))

        Button(
            onClick = {
                onEvent(DescriptionScreenUiEvent.OnAddButton)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E3EF2)),
            shape = RoundedCornerShape(50),
            enabled = uiState.isEnabled()
        ) {
            Text("Add")
        }

    }
}

fun handleSideEffect(
    onAction: (DescriptionScreenActions) -> Unit,
    effect: DescriptionScreenUiSideEffect,
) {

    when (effect) {
        DescriptionScreenUiSideEffect.NoEffect -> {

        }

        DescriptionScreenUiSideEffect.OnBack -> {
            onAction(DescriptionScreenActions.OnBack)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview0(modifier: Modifier = Modifier) {
}
