package com.garpinich.qrscannercsapp.features.scanner.usecase

import com.garpinich.qrscannercsapp.data.model.QrType
import com.garpinich.qrscannercsapp.data.model.ScanResult
import com.garpinich.qrscannercsapp.data.repository.ScanRepository

class SaveScanUseCase(
    private val repository: ScanRepository
) {
    suspend operator fun invoke(raw: String): Output {
        return try {
            val result = ScanResult(
                rawValue = raw,
                type = QrType.detect(raw)
            )
            repository.save(result)
            Output.Success(result)
        } catch (e: Exception) {
            Output.Error(e.message ?: "Unknown error")
        }
    }

    sealed class Output {
        data class Success(val result: ScanResult) : Output()
        data class Error(val message: String) : Output()
    }
}