package com.awaaz.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.awaaz.app.ui.navigation.AwaazNavHost
import com.awaaz.app.ui.theme.AwaazTheme

/**
 * Single-activity host. Compose owns everything from here down; navigation
 * between screens is handled by [AwaazNavHost].
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AwaazTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AwaazNavHost()
                }
            }
        }
    }
}
