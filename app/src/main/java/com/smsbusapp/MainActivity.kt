package com.smsbusapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smsbusapp.widgets.FavoritesWidgetProvider
import com.smsbusapp.ui.MainScreen
import com.smsbusapp.ui.MainViewModel
import com.smsbusapp.ui.theme.SmsBusTheme

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels {
        MainViewModel.Factory((application as SmsBusApplication).container)
    }
    private val launchBusNumberState = mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        launchBusNumberState.value = intent.getStringExtra(EXTRA_BUS_NUMBER)

        setContent {
            SmsBusTheme {
                val context = LocalContext.current
                val permissions = remember {
                    arrayOf(
                        Manifest.permission.SEND_SMS,
                        Manifest.permission.RECEIVE_SMS,
                        Manifest.permission.READ_SMS
                    )
                }
                var hasSmsPermission by remember { mutableStateOf(false) }
                val permissionLauncher = rememberLauncherForActivityResult(
                    ActivityResultContracts.RequestMultiplePermissions()
                ) { result ->
                    hasSmsPermission = result.values.all { it }
                }

                LaunchedEffect(Unit) {
                    hasSmsPermission = permissions.all {
                        ContextCompat.checkSelfPermission(
                            context,
                            it
                        ) == PackageManager.PERMISSION_GRANTED
                    }
                }

                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                MainScreen(
                    uiState = uiState,
                    hasSmsPermission = hasSmsPermission,
                    onRequestPermissions = { permissionLauncher.launch(permissions) },
                    onToggleFavorite = { number ->
                        viewModel.toggleFavorite(number)
                        FavoritesWidgetProvider.requestUpdate(this@MainActivity)
                    },
                    onSendTickets = { busNumber, quantity ->
                        if (hasSmsPermission) {
                            viewModel.sendTickets(busNumber, quantity)
                        }
                    },
                    onRemoveTicket = viewModel::removeTicket,
                    launchBusNumber = launchBusNumberState.value,
                    onLaunchHandled = { launchBusNumberState.value = null }
                )
            }
        }
    }

    override fun onNewIntent(intent: android.content.Intent) {
        super.onNewIntent(intent)
        launchBusNumberState.value = intent.getStringExtra(EXTRA_BUS_NUMBER)
    }

    companion object {
        const val EXTRA_BUS_NUMBER = "extra_bus_number"
    }
}
