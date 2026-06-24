package com.garpinich.qrscannercsapp.features.history

import androidx.lifecycle.viewModelScope
import com.garpinich.qrscannercsapp.core.MviViewModel
import com.garpinich.qrscannercsapp.features.history.usecase.ClearHistoryUseCase
import com.garpinich.qrscannercsapp.features.history.usecase.DeleteScanUseCase
import com.garpinich.qrscannercsapp.features.history.usecase.GetHistoryUseCase
import kotlinx.coroutines.launch

class HistoryViewModel(
    private val getHistoryUseCase: GetHistoryUseCase,
    private val deleteItemUseCase: DeleteScanUseCase,
    private val clearHistoryUseCase: ClearHistoryUseCase
) : MviViewModel<HistoryState, HistoryIntent, HistoryEffect>() {

    override val initialState = HistoryState()

    init {
        when (val output = getHistoryUseCase()) {
            is GetHistoryUseCase.Output.Success -> {
                viewModelScope.launch {
                    output.items.collect { items ->
                        updateState { copy(items = items, isLoading = false) }
                    }
                }
            }
            is GetHistoryUseCase.Output.Error -> {
                updateState { copy(isLoading = false) }
                emitEffect(HistoryEffect.ShowError(output.message))
            }
        }
    }

    override fun processIntent(intent: HistoryIntent) {
        when (intent) {
            is HistoryIntent.DeleteItem -> viewModelScope.launch {
                when (val output = deleteItemUseCase(intent.id)) {
                    is DeleteScanUseCase.Output.Error -> emitEffect(HistoryEffect.ShowError(output.message))
                    is DeleteScanUseCase.Output.Success -> Unit
                }
            }
            is HistoryIntent.ClearAll -> viewModelScope.launch {
                when (val output = clearHistoryUseCase()) {
                    is ClearHistoryUseCase.Output.Error -> emitEffect(HistoryEffect.ShowError(output.message))
                    is ClearHistoryUseCase.Output.Success -> Unit
                }
            }
            is HistoryIntent.NavigateBack -> emitEffect(HistoryEffect.NavigateBack)
        }
    }
}