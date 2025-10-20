package com.x86xfx.mh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.x86xfx.mh.ui.HomeScreen
import com.x86xfx.mh.ui.theme.MapHelperTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MapHelperTheme {
                Scaffold {
                    HomeScreen(
                        modifier = Modifier.padding(it)
                    )
                }
            }
        }
    }
}