package com.garpinich.qrscannercsapp.core.di

import com.garpinich.qrscannercsapp.data.repository.ScanRepository
import com.garpinich.qrscannercsapp.data.repository.ScanRepositoryImpl
import com.garpinich.qrscannercsapp.db.AppDatabase
import com.garpinich.qrscannercsapp.features.history.HistoryViewModel
import com.garpinich.qrscannercsapp.features.history.usecase.ClearHistoryUseCase
import com.garpinich.qrscannercsapp.features.history.usecase.DeleteScanUseCase
import com.garpinich.qrscannercsapp.features.history.usecase.GetHistoryUseCase
import com.garpinich.qrscannercsapp.features.scanner.ScannerViewModel
import com.garpinich.qrscannercsapp.features.scanner.usecase.SaveScanUseCase
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import com.garpinich.qrscannercsapp.platform.DatabaseDriverFactory

val appModule = module {
    single { AppDatabase(get<DatabaseDriverFactory>().createDriver()) }
    single<ScanRepository> { ScanRepositoryImpl(get()) }

    viewModel {
        ScannerViewModel(
            SaveScanUseCase(get())
        )
    }
    viewModel {
        HistoryViewModel(
            GetHistoryUseCase(get()),
            DeleteScanUseCase(get()),
            ClearHistoryUseCase(get())
        )
    }
}
