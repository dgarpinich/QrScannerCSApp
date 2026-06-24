package com.garpinich.qrscannercsapp.data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.garpinich.qrscannercsapp.data.model.QrType
import com.garpinich.qrscannercsapp.data.model.ScanResult
import com.garpinich.qrscannercsapp.db.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class ScanRepositoryImpl(
    private val db: AppDatabase,
): ScanRepository {
    override fun observeAll(): Flow<List<ScanResult>> =
        db.databaseQueries.selectAll()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { entities ->
                entities.map { entity ->
                    ScanResult(
                        id = entity.id,
                        rawValue = entity.raw_value,
                        type = QrType.entries.find { it.name == entity.type } ?: QrType.UNKNOWN,
                        scannedAt = entity.scanned_at,
                    )
                }
            }

    override suspend fun save(result: ScanResult) {
        withContext(Dispatchers.IO) {
            db.databaseQueries.insert(
                raw_value = result.rawValue,
                type = result.type.name,
                scanned_at = result.scannedAt,
            )
        }
    }

    override suspend fun deleteById(id: Long) {
        withContext(Dispatchers.IO) {
            db.databaseQueries.deleteById(id)
        }
    }

    override suspend fun deleteAll() {
        withContext(Dispatchers.IO) {
            db.databaseQueries.deleteAll()
        }
    }
}