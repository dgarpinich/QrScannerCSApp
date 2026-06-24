//
//  CameraViewController.swift
//  iosApp
//
//  Created by Daniil Garpinich on 24.06.2026.
//

import UIKit
import AVFoundation

class CameraViewController: UIViewController, AVCaptureMetadataOutputObjectsDelegate {
    var onQrDetected: ((String) -> Void)?
    private var captureSession: AVCaptureSession?
    private var hasDispatchedQr = false

    override func viewDidLoad() {
        super.viewDidLoad()
        setupCamera()
    }

    private func setupCamera() {
        let session = AVCaptureSession()

        guard let device = AVCaptureDevice.default(for: .video),
              let input = try? AVCaptureDeviceInput(device: device) else { return }

        session.addInput(input)

        let output = AVCaptureMetadataOutput()
        session.addOutput(output)
        output.setMetadataObjectsDelegate(self, queue: .main)
        output.metadataObjectTypes = [.qr]

        let previewLayer = AVCaptureVideoPreviewLayer(session: session)
        previewLayer.videoGravity = .resizeAspectFill
        previewLayer.frame = view.bounds
        view.layer.addSublayer(previewLayer)

        self.captureSession = session

        DispatchQueue.global(qos: .background).async {
            session.startRunning()
        }
    }

    override func viewDidLayoutSubviews() {
        super.viewDidLayoutSubviews()
        view.layer.sublayers?.first?.frame = view.bounds
    }

    func metadataOutput(
        _ output: AVCaptureMetadataOutput,
        didOutput metadataObjects: [AVMetadataObject],
        from connection: AVCaptureConnection
    ) {
        guard !hasDispatchedQr,
              let object = metadataObjects.first as? AVMetadataMachineReadableCodeObject,
              let raw = object.stringValue else { return }
        hasDispatchedQr = true
        onQrDetected?(raw)
    }

    func resetScanning() {
        hasDispatchedQr = false
    }
}
