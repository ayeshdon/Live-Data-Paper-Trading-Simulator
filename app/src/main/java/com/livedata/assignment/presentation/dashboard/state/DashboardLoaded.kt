package com.livedata.assignment.presentation.dashboard.state

import com.livedata.assignment.domain.model.MarketSnapshot
import com.livedata.assignment.domain.model.Portfolio
import com.livedata.assignment.presentation.model.UiText


data class DashboardLoaded(
    val market: MarketSnapshot,
    val livePrice: Double? = null,
    val connectionState: PriceConnectionState = PriceConnectionState.CONNECTING,
    val portfolio: Portfolio = Portfolio.initial(),
    val tradeMessage: UiText? = null,
) : DashboardUiState
