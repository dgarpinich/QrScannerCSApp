package com.garpinich.qrscannercsapp.features.history.usecase

import com.garpinich.qrscannercsapp.data.repository.ScanRepository

class ClearHistoryUseCase(
    private val repository: ScanRepository
) {
    sealed class Output {
        object Success : Output()
        data class Error(val message: String) : Output()
    }

    suspend operator fun invoke(): Output {
        return try {
            repository.deleteAll()
            Output.Success
        } catch (e: Exception) {
            Output.Error(e.message ?: "Unknown error")
        }
    }
}