package com.garpinich.qrscannercsapp.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.garpinich.qrscannercsapp.ui.screens.HistoryScreen
import com.garpinich.qrscannercsapp.ui.screens.ScannerScreen
import com.garpinich.qrscannercsapp.ui.screens.Screen

@Composable
fun App() {
    val backStack = remember { mutableStateListOf<Screen>(Screen.Scanner) }

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            when (backStack.last()) {
                Screen.Scanner -> ScannerScreen { backStack.add(Screen.History) }
                Screen.History -> HistoryScreen {
                    if (backStack.size > 1) backStack.removeLast()
                }
            }
        }
    }
}