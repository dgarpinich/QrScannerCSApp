package com.garpinich.qrscannercsapp.platform

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun CameraPreview(
    modifier: Modifier = Modifier,
    onQrDetected: (String) -> Unit,
)