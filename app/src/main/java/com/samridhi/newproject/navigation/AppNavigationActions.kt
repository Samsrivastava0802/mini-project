package com.samridhi.newproject.navigation

import androidx.navigation.NavController

class AppNavigationActions(
    private val navController: NavController,
    private val onFinish: () -> Unit,
) {
    private fun back() {
        navController.popBackStack()
    }

    private fun finishActivity() {
        onFinish()
    }

}