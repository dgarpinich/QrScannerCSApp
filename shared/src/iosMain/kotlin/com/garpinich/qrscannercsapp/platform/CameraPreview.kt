package com.garpinich.qrscannercsapp.platform

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitViewController

@Composable
actual fun CameraPreview(
    modifier: Modifier,
    onQrDetected: (String) -> Unit
) {
    val onQrDetectedState = rememberUpdatedState(onQrDetected)
    val controllerFactory = IosCameraControllerProvider.factory

    if (controllerFactory == null) {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            Text("Problem with camera controller")
        }
    } else {
        UIKitViewController(
            modifier = modifier,
            factory = {
                controllerFactory { raw ->
                    onQrDetectedState.value(raw)
                }
            },
            update = { }
        )
    }
}

