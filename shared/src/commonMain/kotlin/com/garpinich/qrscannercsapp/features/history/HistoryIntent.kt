package com.garpinich.qrscannercsapp.features.history

sealed class HistoryIntent {
    data class DeleteItem(val id: Long) : HistoryIntent()
    object ClearAll : HistoryIntent()
    object NavigateBack : HistoryIntent()
}
