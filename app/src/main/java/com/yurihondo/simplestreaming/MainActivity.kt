package com.yurihondo.simplestreaming

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import com.yurihondo.simplestreaming.data.repository.LiveStreamingRepository
import com.yurihondo.simplestreaming.ui.SimpleStreamingApp
import com.yurihondo.simplestreaming.ui.theme.SimpleStreamingTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var streamingRepository: LiveStreamingRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        // Required for targetSdk 35+, where edge-to-edge is enforced.
        // Also sets legible system bar icon colors for light/dark themes.
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        // Let the bottom NavigationBar color extend under the 3-button navigation bar.
        window.isNavigationBarContrastEnforced = false
        setContent {
            SimpleStreamingTheme {
                SimpleStreamingApp()
            }
        }
    }

    override fun onStop() {
        super.onStop()
        // Stop streaming when app is in background for safety
        lifecycleScope.launch { streamingRepository.stopStreaming() }
    }
}
