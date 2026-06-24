package com.garpinich.qrscannercsapp.features.scanner

sealed class ScannerIntent {
    object StopScanning : ScannerIntent()
    data class QrDetected(val raw: String) : ScannerIntent()
    object DismissResult : ScannerIntent()
    object NavigateToHistory : ScannerIntent()
}