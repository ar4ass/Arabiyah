package com.arabiyah.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.arabiyah.app.ui.navigation.ArabiyahApp
import com.arabiyah.app.ui.theme.ArabiyahTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArabiyahTheme {
                ArabiyahApp()
            }
        }
    }
}
