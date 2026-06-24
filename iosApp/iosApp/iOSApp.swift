import SwiftUI
import Shared

@main
struct iOSApp: App {
    
    init() {
        PlatformModuleKt.doInitKoin()
    }
    
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
