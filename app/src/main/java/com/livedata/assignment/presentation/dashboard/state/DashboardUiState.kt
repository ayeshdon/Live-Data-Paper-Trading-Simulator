package com.livedata.assignment.presentation.dashboard.state

import com.livedata.assignment.domain.model.MarketSnapshot

sealed interface DashboardUiState {
    data object Loading : DashboardUiState
    data class Loaded(
        val market: MarketSnapshot,
        val livePrice: Double? = null,
        val connectionState: PriceConnectionState = PriceConnectionState.CONNECTING,
    ) : DashboardUiState
    data class Error(val message: String) : DashboardUiState
}

enum class PriceConnectionState {
    CONNECTING,
    LIVE,
    RECONNECTING,
}
