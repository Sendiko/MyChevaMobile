package org.chevalierlab.my

import android.Manifest.permission.POST_NOTIFICATIONS
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.Firebase
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.messaging
import kotlinx.coroutines.launch
import org.chevalierlab.my.auth.login.domain.LoginRepository
import org.chevalierlab.my.core.App
import org.chevalierlab.my.core.ui.theme.MyChevaTheme
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {
    private val loginRepository: LoginRepository by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        Firebase.messaging.subscribeToTopic("announcement")
        FirebaseMessaging.getInstance().token.addOnCompleteListener(
            OnCompleteListener { task ->
                if (!task.isSuccessful) {
                    Log.w("MainActivity", "Fetching FCM registration token failed", task.exception)
                    return@OnCompleteListener
                }
                val token = task.result
                // Save token to DataStore
                lifecycleScope.launch {
                    loginRepository.saveFcmToken(token)
                    Log.d("MainActivity", "FCM token saved: $token")
                }
            })
        requestNotificationPermission()
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            MyChevaTheme {
                App()
            }
        }
    }


    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val hasPermission = ContextCompat.checkSelfPermission(
                this,
                POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED

            if (!hasPermission) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(POST_NOTIFICATIONS),
                    0
                )
            }
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}