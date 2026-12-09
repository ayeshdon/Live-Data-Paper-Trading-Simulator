package com.livedata.assignment.presentation.dashboard

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.livedata.assignment.presentation.dashboard.component.ErrorContent
import com.livedata.assignment.presentation.dashboard.component.LoadingContent
import com.livedata.assignment.presentation.dashboard.component.MarketDashboard
import com.livedata.assignment.presentation.dashboard.state.DashboardError
import com.livedata.assignment.presentation.dashboard.state.DashboardLoaded
import com.livedata.assignment.presentation.dashboard.state.DashboardLoading
import com.livedata.assignment.presentation.dashboard.state.DashboardUiState


@Composable
fun DashboardScreen(viewModel: DashboardViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    when (val state = uiState) {
        DashboardLoading -> LoadingContent()
        is DashboardError -> ErrorContent(
            message = state.message,
            onRetry = viewModel::loadMarket,
        )
        is DashboardLoaded -> MarketDashboard(
            market = state.market,
            currentPrice = state.livePrice ?: state.market.currentPrice,
            connectionState = state.connectionState,
            portfolio = state.portfolio,
            tradeMessage = state.tradeMessage,
            onBuyUsd = viewModel::buyUsd,
            onSellBtc = viewModel::sellBtc,
        )
    }
}
