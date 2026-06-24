package com.garpinich.qrscannercsapp.features.scanner

import androidx.lifecycle.viewModelScope
import com.garpinich.qrscannercsapp.core.MviViewModel
import com.garpinich.qrscannercsapp.features.scanner.usecase.SaveScanUseCase
import kotlinx.coroutines.launch

class ScannerViewModel(
    private val saveScanUseCase: SaveScanUseCase,
) : MviViewModel<ScannerState, ScannerIntent, ScannerEffect>() {
    override val initialState = ScannerState()

    private fun handleQrDetected(raw: String) {
        if (!state.value.isScanning) return
        updateState { copy(isScanning = false) }

        viewModelScope.launch {
            when (val output = saveScanUseCase(raw)) {
                is SaveScanUseCase.Output.Success -> {
                    updateState { copy(lastResult = output.result) }
                }
                is SaveScanUseCase.Output.Error -> {
                    updateState { copy(isScanning = true) }
                    emitEffect(ScannerEffect.ShowError(output.message))
                }
            }
        }
    }

    override fun processIntent(intent: ScannerIntent) {
        when (intent) {

            is ScannerIntent.StopScanning ->
                updateState { copy(isScanning = false) }

            is ScannerIntent.QrDetected -> handleQrDetected(intent.raw)

            is ScannerIntent.DismissResult ->
                updateState { copy(lastResult = null, isScanning = true) }

            is ScannerIntent.NavigateToHistory ->
                emitEffect(ScannerEffect.OpenHistory)
        }
    }
}