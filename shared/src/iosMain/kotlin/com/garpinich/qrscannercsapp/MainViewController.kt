package com.garpinich.qrscannercsapp

import androidx.compose.ui.window.ComposeUIViewController
import com.garpinich.qrscannercsapp.platform.IosCameraControllerProvider
import com.garpinich.qrscannercsapp.platform.IosCameraViewControllerFactory
import com.garpinich.qrscannercsapp.ui.App

fun MainViewController(
    createCameraViewController: IosCameraViewControllerFactory? = null,
) = ComposeUIViewController {
    IosCameraControllerProvider.factory = createCameraViewController
    App()
}