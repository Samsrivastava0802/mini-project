package com.samridhi.newproject.presentation.descriptionscreen

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samridhi.newproject.data.repositories.UserLocalRepositories.Companion.USER_ID
import com.samridhi.newproject.domain.GetUserLocalDataUseCase
import com.samridhi.newproject.domain.InsertNoteDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DescriptionScreenViewModel @Inject constructor(
    private val insertNoteDataUseCase: InsertNoteDataUseCase,
    private val getUserLocalDataUseCase: GetUserLocalDataUseCase
) : ViewModel() {

    var uiState by mutableStateOf(DescriptionScreenUiState())
        private set

    var uiSideEffect by mutableStateOf<DescriptionScreenUiSideEffect>(
        DescriptionScreenUiSideEffect.NoEffect
    )

    init {
        viewModelScope.launch {
            getUserLocalDataUseCase(USER_ID).collect { email ->
                uiState = uiState.copy(userId = email)
            }
        }
    }

    fun onEvent(event: DescriptionScreenUiEvent) {
        when (event) {
            DescriptionScreenUiEvent.OnAddButton -> {
                viewModelScope.launch {
                    insertNoteDataUseCase.invoke(
                        title = uiState.title.text,
                        description = uiState.description.text,
                        userId = uiState.userId
                    )
                    Log.d("lion89", "onEvent: $uiState.title.text, $uiState.description.text, $uiState.userId ")
                    uiState = uiState.copy(
                        noteDataList = uiState.noteDataList + NoteData(
                            titleData = uiState.title.text,
                            descriptionText = uiState.description.text
                        ),
                        title = TextFieldValue(),
                        description = TextFieldValue()
                    )
                   uiSideEffect = DescriptionScreenUiSideEffect.OnBack
                }
            }

            is DescriptionScreenUiEvent.OnDescriptionChange -> {
                uiState = uiState.copy(description = event.descriptionText)
            }

            is DescriptionScreenUiEvent.OnTitleChange -> {
                uiState = uiState.copy(title = event.titleText)
            }
        }
    }

    fun resetSideEffects() {
        uiSideEffect = DescriptionScreenUiSideEffect.NoEffect
    }

}

data class DescriptionScreenUiState(
    val userId : String = "",
    val title: TextFieldValue = TextFieldValue(),
    val description: TextFieldValue = TextFieldValue(),
    val addButton: String = "",
    val noteDataList: List<NoteData> = emptyList(),
) {
    fun isEnabled() = title.text.isNotEmpty() && description.text.isNotEmpty()
}

data class NoteData(
    val titleData: String,
    val descriptionText: String,
)

sealed class DescriptionScreenUiEvent {
    data class OnTitleChange(val titleText: TextFieldValue) : DescriptionScreenUiEvent()
    data class OnDescriptionChange(val descriptionText: TextFieldValue) : DescriptionScreenUiEvent()
    data object OnAddButton : DescriptionScreenUiEvent()
}

sealed class DescriptionScreenUiSideEffect{
    data object NoEffect : DescriptionScreenUiSideEffect()
    data object OnBack : DescriptionScreenUiSideEffect()
}