package com.example.bitlab

import com.example.bitlab.ui.theme.BitLabTheme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

/**
 * Точка входа. Вся логика — в отдельных файлах.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BitLabTheme {
                BitLabApp()
            }
        }
    }
}
