package com.livedata.assignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.Color
import com.livedata.assignment.presentation.dashboard.DashboardViewModel
import com.livedata.assignment.presentation.dashboard.DashboardScreen
import com.livedata.assignment.ui.theme.LiveDataAssignmentNextTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val dashboardViewModel: DashboardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LiveDataAssignmentNextTheme(dynamicColor = false) {
                Surface(color = Color(0xFF0B0E11)) {
                    DashboardScreen(viewModel = dashboardViewModel)
                }
            }
        }
    }
}
