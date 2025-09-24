package com.samridhi.newproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.samridhi.newproject.navigation.AppNavGraph
import com.samridhi.newproject.navigation.AppNavigationActions
import com.samridhi.newproject.navigation.AppScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                NoteApp(
                    onNavigationEnd = {
                        finish()
                    }
                )
            }
        }
    }
}

@Composable
fun NoteApp(
    onNavigationEnd: () -> Unit,
) {
    val navController = rememberNavController()
    val navActions = remember(navController) {
        AppNavigationActions(navController, onNavigationEnd)
    }
    AppNavGraph(
        navController = navController,
        navActions = navActions,
        startDestination = AppScreen.OnBoardingScreen.route
    )
}

