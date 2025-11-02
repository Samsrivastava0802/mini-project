package com.samridhi.newproject.presentation.edittextscreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class EditTextScreenViewModel @Inject constructor() : ViewModel() {
//    var uiState by mutableStateOf(EditTextScreenUiState())
//        private set

//    private val _uiState = MutableLiveData(EditTextScreenUiState())
//    val uiState: LiveData<EditTextScreenUiState> = _uiState

    private val _uiState = MutableStateFlow(EditTextScreenUiState())
    // Public read-only state
    val uiState: StateFlow<EditTextScreenUiState> = _uiState

    fun onEvent(event: EditTextScreenUiEvent){
       when(event)  {
           is EditTextScreenUiEvent.OnUserNameChange -> {
//               val updatedState = _uiState.value?.copy(
//                   nameTextField = event.userNameText
//               )
//               _uiState.value = updatedState
               _uiState.update { currentState ->
                   currentState.copy(
                       nameTextField = event.userNameText
                   )
               }
           }
       }
    }
}

data class EditTextScreenUiState(
    val nameTextField: TextFieldValue = TextFieldValue()
)

sealed interface EditTextScreenUiEvent {
    data class OnUserNameChange(val userNameText: TextFieldValue) : EditTextScreenUiEvent
}