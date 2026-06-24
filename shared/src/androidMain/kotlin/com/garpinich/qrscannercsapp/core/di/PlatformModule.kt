package com.garpinich.qrscannercsapp.core.di

import com.garpinich.qrscannercsapp.platform.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val platformModule = module {
    single { DatabaseDriverFactory(androidContext()) }
}
