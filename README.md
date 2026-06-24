# QR Scanner — Kotlin Multiplatform / Compose Multiplatform

A QR code scanner for Android and iOS built with KMP and Compose Multiplatform.
Android is the primary target and works end-to-end. iOS wires the native camera layer into Compose.

---

## Build & Run

### Android

```bash
./gradlew :androidApp:assembleDebug
```

Or open the project in Android Studio / Fleet and use the `androidApp` run configuration.  
Requires a physical device or emulator with camera support (API 24+).

### iOS

```bash
open iosApp/iosApp.xcodeproj
```

Select a simulator or device in Xcode and run. Requires Xcode 15+ and a Mac with Apple Silicon or Intel chip.  
The shared Kotlin framework is built automatically by the Xcode build phase.

---

## Architecture

### Shared layer (`shared/commonMain`)

All business logic lives here:

- **MVI** — `MviViewModel<State, Intent, Effect>` base class backed by `StateFlow` + `SharedFlow`
- **Use cases** — `SaveScanUseCase`, `GetHistoryUseCase`, `DeleteScanUseCase`, `ClearHistoryUseCase`
- **Repository** — `ScanRepository` interface + `ScanRepositoryImpl` backed by SQLDelight
- **DI** — Koin (`appModule` in shared, `platformModule` per platform, started in `Application` on Android and `initKoin()` on iOS)
- **UI** — Compose Multiplatform screens (`ScannerScreen`, `HistoryScreen`) shared across both platforms

### Platform seam — `CameraPreview`

The camera is the one hard boundary. The contract is a single `expect` composable:

```kotlin
// commonMain
@Composable
expect fun CameraPreview(modifier: Modifier, onQrDetected: (String) -> Unit)
```

**Android `actual`** — CameraX (`Preview` + `ImageAnalysis`) with ML Kit barcode scanning.  
Permission is requested inline via Accompanist. Resources are released in `DisposableEffect`.

**iOS `actual`** — `UIKitViewController` wraps a native `UIViewController` provided by the iOS app.  
The factory is injected via `MainViewController(createCameraViewController:)`, which the Swift entry point calls with a `CameraHostingController` wrapping an `AVCaptureSession`.

### iOS wiring

Swift creates the native camera controller and passes it into the shared Compose layer:

```
iOSApp → MainViewController(createCameraViewController:)
       → IosCameraControllerProvider (holds the factory)
       → CameraPreview actual → UIKitViewController(factory: { controllerFactory(...) })
```

The `CameraViewController` uses `AVCaptureMetadataOutput` with `.main` queue dispatch and `AVCaptureVideoPreviewLayer` for the live feed.

---

## Assumptions

- **What to do with a decoded code** — show the raw value in a dialog, save every scan to a local SQLite history. Small scope, easy to defend.
- **iOS completeness** — camera runs, permissions are declared in `Info.plist`, scanning fires the callback. The UI is fully shared via Compose MP; no SwiftUI screens were added.
- **`IosCameraControllerProvider` singleton** — a pragmatic tradeoff to bridge the Kotlin/Swift boundary without adding a separate DI layer on the iOS side. The factory is set once before Compose starts in `MainViewController`.
- **Accompanist permissions on Android** — the alternative (manual `ActivityResultLauncher`) would require more plumbing in the platform layer with no meaningful gain for this scope.
- **No dedicated splash / onboarding** — scanning starts immediately on launch.
