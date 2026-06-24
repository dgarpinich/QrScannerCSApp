package com.garpinich.qrscannercsapp.features.history

import com.garpinich.qrscannercsapp.data.model.ScanResult

data class HistoryState(
    val items: List<ScanResult> = emptyList(),
    val isLoading: Boolean = true
)
