package com.garpinich.qrscannercsapp.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.garpinich.qrscannercsapp.features.scanner.ScannerEffect
import com.garpinich.qrscannercsapp.features.scanner.ScannerIntent
import com.garpinich.qrscannercsapp.features.scanner.ScannerViewModel
import com.garpinich.qrscannercsapp.platform.CameraPreview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ScannerScreen(
    viewModel: ScannerViewModel = koinViewModel(),
    onHistoryClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is ScannerEffect.OpenHistory -> onHistoryClick()
                is ScannerEffect.ShowError -> errorMessage = effect.message
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (state.isScanning) {
            CameraPreview(modifier = Modifier.fillMaxSize()) { raw ->
                viewModel.processIntent(ScannerIntent.QrDetected(raw))
            }
        }

        Button(
            onClick = onHistoryClick,
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) {
            Text("History")
        }
    }

    state.lastResult?.let { result ->
        AlertDialog(
            onDismissRequest = { viewModel.processIntent(ScannerIntent.DismissResult) },
            title = { Text("Result") },
            text = { Text(result.rawValue) },
            confirmButton = {
                TextButton(
                    onClick = { viewModel.processIntent(ScannerIntent.DismissResult) }
                ) {
                     Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    viewModel.processIntent(ScannerIntent.DismissResult)
                    onHistoryClick()
                }) {
                    Text("To History")
                }
            }
        )
    }

    errorMessage?.let { message ->
        AlertDialog(
            onDismissRequest = { errorMessage = null },
            title = { Text("Error") },
            text = { Text(message) },
            confirmButton = {
                TextButton(onClick = { errorMessage = null }) {
                    Text("OK")
                }
            }
        )
    }
}