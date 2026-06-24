package com.garpinich.qrscannercsapp
import android.app.Application
import com.garpinich.qrscannercsapp.core.di.appModule
import com.garpinich.qrscannercsapp.core.di.platformModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
class QrScannerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@QrScannerApplication)
            modules(platformModule, appModule)
        }
    }
}
