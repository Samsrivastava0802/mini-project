package com.samridhi.newproject.presentation.homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.samridhi.newproject.alias.AppDrawable
import com.samridhi.newproject.navigation.HomeScreenActions
import com.samridhi.newproject.ui.theme.black
import com.samridhi.newproject.ui.theme.cream
import com.samridhi.newproject.ui.theme.lightPink2

@Composable
fun HomeScreen(
  //  id: String? = null,
    viewModel: HomeScreenViewModel = hiltViewModel(),
    onActions: (HomeScreenActions) -> Unit,
    ) {
    Scaffold(
        floatingActionButton = {
            Row(
                modifier = Modifier
                    .wrapContentSize()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.size(4.dp))
                Icon(
                    modifier = Modifier
                        .size(34.dp)
                        .clickable {
                         viewModel.onEvent(HomeScreenUiEvent.OnAddButton)
                        },
                    tint = black,
                    painter = painterResource(id = AppDrawable.add),
                    contentDescription = ""
                )
            }
        }
    ) { innerPadding ->
        HomeScreenContext(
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
//
//    LaunchedEffect(id) {
//        if (id != null){
//            viewModel.loadNotes()
//        }
//    }


}

@Composable
fun HomeScreenContext(
    modifier: Modifier = Modifier,
    uiState: HomeScreenUiState,
    onEvent: (HomeScreenUiEvent) -> Unit
) {
    Column(
        modifier = modifier
    ) {
        LazyColumn(
            modifier = modifier
        ){
            items(uiState.items){note ->
                NoteItem(note)
            }
        }
    }
}


@Composable
fun NoteItem(
    note: NoteInfo
) {
    Column(
        modifier = Modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .padding(14.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(color = cream)
                .padding(16.dp)
        ) {
            Text(
                modifier = Modifier.align(Alignment.Center),
                text = note.text,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = Color.Black,
                    fontSize = 12.sp
                )
            )
        }
    }
}

fun handleSideEffect(
    onAction: (HomeScreenActions) -> Unit,
    effect: HomeScreenUiSideEffect,
) {

    when (effect) {
        HomeScreenUiSideEffect.NoEffect -> {

        }
        HomeScreenUiSideEffect.OpenDetailScreen -> {
         onAction(HomeScreenActions.OpenDescriptionScreen)
        }
    }
}
@Preview(showBackground = true)
@Composable
fun Preview8() {
    Column(modifier = Modifier.fillMaxSize()) {
        //NoteItem()
    }
}