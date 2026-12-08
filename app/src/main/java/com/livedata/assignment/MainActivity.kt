package com.livedata.assignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.livedata.assignment.data.remote.BinanceApi
import com.livedata.assignment.data.remote.BinanceMarketRemoteDataSource
import com.livedata.assignment.data.repository.MarketRepositoryImpl
import com.livedata.assignment.domain.usecase.GetMarketSnapshotUseCase
import com.livedata.assignment.presentation.dashboard.DashboardViewModel
import com.livedata.assignment.presentation.dashboard.DashboardViewModelFactory
import com.livedata.assignment.presentation.dashboard.DashboardScreen
import com.livedata.assignment.ui.theme.LiveDataAssignmentNextTheme

class MainActivity : ComponentActivity() {
    private val dashboardViewModelFactory by lazy {
        DashboardViewModelFactory(
            GetMarketSnapshotUseCase(
                MarketRepositoryImpl(
                    BinanceMarketRemoteDataSource(BinanceApi.create()),
                ),
            ),
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LiveDataAssignmentNextTheme(dynamicColor = false) {
                Surface(color = Color(0xFF0B0E11)) {
                    val dashboardViewModel: DashboardViewModel =
                        viewModel(factory = dashboardViewModelFactory)
                    DashboardScreen(viewModel = dashboardViewModel)
                }
            }
        }
    }
}
