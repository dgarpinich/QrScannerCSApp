package com.garpinich.qrscannercsapp.features.scanner

sealed class ScannerEffect {
    object OpenHistory : ScannerEffect()
    data class ShowError(val message: String) : ScannerEffect()
}