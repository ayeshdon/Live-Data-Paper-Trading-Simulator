package com.livedata.assignment.presentation.dashboard

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.livedata.assignment.presentation.dashboard.state.DashboardUiState
import com.livedata.assignment.presentation.dashboard.component.ErrorContent
import com.livedata.assignment.presentation.dashboard.component.LoadingContent
import com.livedata.assignment.presentation.dashboard.component.MarketDashboard

@Composable
fun DashboardScreen(viewModel: DashboardViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    when (val state = uiState) {
        DashboardUiState.Loading -> LoadingContent()
        is DashboardUiState.Error -> ErrorContent(
            message = state.message,
            onRetry = viewModel::loadMarket,
        )
        is DashboardUiState.Loaded -> MarketDashboard(
            market = state.market,
            currentPrice = state.livePrice ?: state.market.currentPrice,
            connectionState = state.connectionState,
        )
    }
}
