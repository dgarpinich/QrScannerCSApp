package com.garpinich.qrscannercsapp.features.scanner

import com.garpinich.qrscannercsapp.data.model.ScanResult

data class ScannerState(
    val isScanning: Boolean = true,
    val lastResult: ScanResult? = null,
)
