package com.samridhi.newproject.presentation.edittextscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.collectAsState


@Composable
fun EditTextScreen(
    viewModel: EditTextScreenViewModel = hiltViewModel()
) {
    //val uiState by viewModel.uiState.observeAsState(EditTextScreenUiState())
    val uiState by viewModel.uiState.collectAsState()

    EditTextScreenContent(
        uiState = uiState,
        onEvent = viewModel::onEvent
    )
}

@Composable
fun EditTextScreenContent(
    modifier: Modifier = Modifier,
    uiState: EditTextScreenUiState,
    onEvent: (EditTextScreenUiEvent) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Spacer(modifier = Modifier.size(140.dp))
        TextField(
            value = uiState.nameTextField,
            onValueChange = {
                onEvent(EditTextScreenUiEvent.OnUserNameChange(it))
            },
            label = { Text("name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
    }
}


