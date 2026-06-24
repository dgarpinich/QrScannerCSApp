import com.garpinich.qrscannercsapp.core.di.appModule
import com.garpinich.qrscannercsapp.platform.DatabaseDriverFactory
import org.koin.core.context.startKoin
import org.koin.dsl.module

val iosModule = module {
    single { DatabaseDriverFactory() }
}
fun initKoin() {
    startKoin {
        modules(iosModule, appModule)
    }
}