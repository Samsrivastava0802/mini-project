package com.samridhi.newproject.presentation.homescreen

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samridhi.newproject.data.repositories.UserLocalRepositories.Companion.USER_ID
import com.samridhi.newproject.domain.GetNotesDataUseCase
import com.samridhi.newproject.domain.GetUserLocalDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val getNotesDataUseCase: GetNotesDataUseCase,
    private val getUserLocalDataUseCase: GetUserLocalDataUseCase,
) : ViewModel() {


    var uiState by mutableStateOf(HomeScreenUiState())
        private set

    var uiSideEffect by mutableStateOf<HomeScreenUiSideEffect>(
        HomeScreenUiSideEffect.NoEffect
    )

    init {
        loadUserNotes()
    }

    private fun loadUserNotes() {
        viewModelScope.launch {
            /*
                        //   val notes = getNotesDataUseCase(getUserLocalDataUseCase(USER_ID).firstOrNull() ?: "")
                  uiState = uiState.copy(
                items = getNotesDataUseCase(
                    getUserLocalDataUseCase(USER_ID).firstOrNull() ?: ""
                ).map { NoteInfo(text = it.title) }
            )
             */
            getUserLocalDataUseCase(USER_ID)
                .catch { e ->
                    Log.e("HomeScreen", "Error", e)
                }
                .collect { email ->
                    if (email.isNotEmpty()) {
                        try {
                            val notes = getNotesDataUseCase(email)
                            uiState = uiState.copy(
                                items = notes.map { NoteInfo(text = it.title) }
                            )
                        } catch (e: Exception) {
                            Log.e("HomeScreen", "Error loading notes", e)
                        }
                    }
                }
        }
    }

    fun onEvent(event: HomeScreenUiEvent) {
        when (event) {
            HomeScreenUiEvent.OnAddButton -> {
                uiSideEffect = HomeScreenUiSideEffect.OpenDetailScreen
            }
        }
    }

    fun resetSideEffects() {
        uiSideEffect = HomeScreenUiSideEffect.NoEffect
    }
}

data class HomeScreenUiState(
    val plusIcon: String = "",
    val items: List<NoteInfo> = emptyList(),
)

data class NoteInfo(
    val text: String = "",
)

sealed class HomeScreenUiEvent {
    data object OnAddButton : HomeScreenUiEvent()
}

sealed class HomeScreenUiSideEffect {
    data object NoEffect : HomeScreenUiSideEffect()
    data object OpenDetailScreen : HomeScreenUiSideEffect()
}