package com.example.webliga

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.webliga.navigation.AppNavGraph
import com.example.webliga.ui.theme.WebLigaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WebLigaTheme {
                AppNavGraph()
            }
        }
    }
}
