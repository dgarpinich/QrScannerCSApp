//  iosApp
//
//  Created by Daniil Garpinich on 24.06.2026.
//

import UIKit

class CameraHostingController: UIViewController {
    private let cameraViewController: CameraViewController

    init(onQrDetected: @escaping (String) -> Void) {
        self.cameraViewController = CameraViewController()
        self.cameraViewController.onQrDetected = onQrDetected
        super.init(nibName: nil, bundle: nil)
    }

    required init?(coder: NSCoder) {
        fatalError("init(coder:) has not been implemented")
    }

    override func viewDidLoad() {
        super.viewDidLoad()
        addChild(cameraViewController)
        view.addSubview(cameraViewController.view)
        cameraViewController.view.frame = view.bounds
        cameraViewController.didMove(toParent: self)
    }

    override func viewDidLayoutSubviews() {
        super.viewDidLayoutSubviews()
        cameraViewController.view.frame = view.bounds
    }
}
