package com.garpinich.qrscannercsapp.features.history

sealed class HistoryEffect {
    object NavigateBack : HistoryEffect()
    data class ShowError(val message: String) : HistoryEffect()
}