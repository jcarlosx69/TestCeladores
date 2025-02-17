package com.example.nuavaapptestceladores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import com.example.nuavaapptestceladores.LocalActivity
import com.example.nuavaapptestceladores.TestApp  // Importa TestApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CompositionLocalProvider(LocalActivity provides this) {
                TestApp()
            }
        }
    }
}
