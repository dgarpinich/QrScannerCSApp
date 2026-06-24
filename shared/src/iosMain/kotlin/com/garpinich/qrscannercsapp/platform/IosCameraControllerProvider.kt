package com.garpinich.qrscannercsapp.platform

import platform.UIKit.UIViewController

typealias IosCameraViewControllerFactory = ((String) -> Unit) -> UIViewController

object IosCameraControllerProvider {
    var factory: IosCameraViewControllerFactory? = null
}

