package com.example.eduardo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.eduardo.ui.theme._4FunTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            _4FunTheme {
                LoginScreen(
                    onGoogleClick = {
                        // TODO: chamar Firebase Google Sign-In
                    }
                )
            }
        }
    }
}
