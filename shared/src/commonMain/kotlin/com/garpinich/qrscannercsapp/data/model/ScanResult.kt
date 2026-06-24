package com.garpinich.qrscannercsapp.data.model

import com.garpinich.qrscannercsapp.platform.currentTimeMillis

data class ScanResult(
    val id: Long = 0,
    val rawValue: String,
    val type: QrType,
    val scannedAt: Long = currentTimeMillis(),
)
