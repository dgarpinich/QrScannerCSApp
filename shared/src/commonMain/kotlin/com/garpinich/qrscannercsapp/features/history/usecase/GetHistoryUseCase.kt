package com.garpinich.qrscannercsapp.features.history.usecase

import com.garpinich.qrscannercsapp.data.model.ScanResult
import com.garpinich.qrscannercsapp.data.repository.ScanRepository
import kotlinx.coroutines.flow.Flow

class GetHistoryUseCase(
    private val repository: ScanRepository
) {
    operator fun invoke(): Output {
        return try {
            Output.Success(repository.observeAll())
        } catch (e: Exception) {
            Output.Error(e.message ?: "Unknown error")
        }
    }
    sealed class Output {
        data class Success(val items: Flow<List<ScanResult>>) : Output()
        data class Error(val message: String) : Output()
    }
}