package com.psyfen.taskapp21

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.psyfen.taskapp21.ui.screens.HomeViewModel
import com.psyfen.taskapp21.ui.theme.TaskApp21Theme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.psyfen.taskapp21.ui.screens.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskApp21Theme {
                val viewModel: HomeViewModel = viewModel()
                HomeScreen(viewModel)

            }
        }
    }
}

