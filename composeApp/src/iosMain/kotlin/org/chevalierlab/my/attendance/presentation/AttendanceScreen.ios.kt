package org.chevalierlab.my.attendance.presentation

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.kashif.cameraK.controller.CameraController
import com.kashif.cameraK.enums.CameraLens
import com.kashif.cameraK.enums.Directory
import com.kashif.cameraK.enums.FlashMode
import com.kashif.cameraK.enums.ImageFormat
import com.kashif.cameraK.permissions.providePermissions
import com.kashif.cameraK.ui.CameraPreview
import com.kashif.qrscannerplugin.rememberQRScannerPlugin
import kotlinx.coroutines.delay
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.chevalierlab.my.core.ui.theme.PoppinsFamily

@OptIn(ExperimentalSharedTransitionApi::class, ExperimentalMaterial3Api::class)
@Composable
actual fun SharedTransitionScope.AttendanceScreen(
    state: AttendanceState,
    onEvent: (AttendanceEvent) -> Unit,
    onNavigateBack: () -> Unit,
    animatedContentScope: AnimatedContentScope,
) {
    val cameraController = remember { mutableStateOf<CameraController?>(null) }
    val permissions = providePermissions()
    var cameraPermissionState by remember { mutableStateOf(permissions.hasCameraPermission()) }
    val qrCodeScannerPlugin = rememberQRScannerPlugin()

    LaunchedEffect(key1 = qrCodeScannerPlugin.getQrCodeFlow(), key2 = state.isScanning) {
        if (state.isScanning) {
            qrCodeScannerPlugin.getQrCodeFlow().collect { result ->
                onEvent(AttendanceEvent.OnEventIdRead(state.token, result, state.userId))
            }
        }
    }

    if (!cameraPermissionState) {
        permissions.RequestCameraPermission(
            onGranted = { cameraPermissionState = true },
            onDenied = { }
        )
    }

    LaunchedEffect(key1 = state.notificationMessage) {
        if (state.notificationMessage.asString().isNotEmpty()) {
            delay(2000)
            onEvent(AttendanceEvent.OnClearState)
        }
    }

    LaunchedEffect(key1 = state.isRequestSuccess) {
        if (state.isRequestSuccess) {
            delay(2000)
            onNavigateBack()
        }
    }

    NotificationBox(
        message = state.notificationMessage.asComposableString(),
        isLoading = state.isLoading,
        isErrorNotification = state.isRequestFailed
    ) {
        Scaffold(
            modifier = Modifier
                .sharedBounds(
                    sharedContentState = rememberSharedContentState(key = "presensi"),
                    animatedVisibilityScope = animatedContentScope
                ),
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = "Absensi",
                            fontFamily = PoppinsFamily(),
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = Color.Black,
                        navigationIconContentColor = Color.Black
                    )
                )
            },
            containerColor = Color.Transparent
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = paddingValues.calculateTopPadding()),
            ) {
                CameraPreview(
                    modifier = Modifier.fillMaxSize(),
                    cameraConfiguration = {
                        setCameraLens(CameraLens.BACK)
                        setFlashMode(FlashMode.OFF)
                        setImageFormat(ImageFormat.JPEG)
                        setImageFormat(ImageFormat.PNG)
                        setDirectory(Directory.PICTURES)
                        addPlugin(qrCodeScannerPlugin)
                    },
                    onCameraControllerReady = {
                        cameraController.value = it
                        qrCodeScannerPlugin.startScanning()
                        println("Camera Controller Ready ${cameraController.value}")
                    }
                )
            }
        }
    }

}