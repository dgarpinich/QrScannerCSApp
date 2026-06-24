package com.garpinich.qrscannercsapp.data.repository

import com.garpinich.qrscannercsapp.data.model.ScanResult
import kotlinx.coroutines.flow.Flow

interface ScanRepository {
    fun observeAll(): Flow<List<ScanResult>>
    suspend fun save(result: ScanResult)
    suspend fun deleteById(id: Long)
    suspend fun deleteAll()
}