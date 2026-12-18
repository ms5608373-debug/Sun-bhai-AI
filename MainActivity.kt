package com.sunbhai.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sunbhai.ai.ui.ChatScreen
import com.sunbhai.ai.ui.theme.SunBhaiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SunBhaiTheme {
                ChatScreen()
            }
        }
    }
}
