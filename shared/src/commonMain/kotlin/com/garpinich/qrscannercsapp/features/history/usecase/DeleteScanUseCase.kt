package com.garpinich.qrscannercsapp.features.history.usecase

import com.garpinich.qrscannercsapp.data.repository.ScanRepository

class DeleteScanUseCase(
    private val repository: ScanRepository
) {
    suspend operator fun invoke(id: Long): Output {
        return try {
            repository.deleteById(id)
            Output.Success
        } catch (e: Exception) {
            Output.Error(e.message ?: "Unknown error")
        }
    }

    sealed class Output {
        object Success : Output()
        data class Error(val message: String) : Output()
    }
}