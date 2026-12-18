package com.example.lab7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.lab7.ui.theme.Lab7Theme
import com.example.lab7.ui.theme.RobotCleanerScreen
import com.example.lab7.ui.theme.SettingsScreen
import com.example.lab7.ui.theme.CleaningDetailsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab7Theme {
                 RobotCleanerScreen()
                // SettingsScreen()
                // CleaningDetailsScreen()
            }
        }
    }
}