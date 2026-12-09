package com.livedata.assignment.domain.repository

import com.livedata.assignment.domain.model.Portfolio
import com.livedata.assignment.domain.model.Trade
import kotlinx.coroutines.flow.Flow

interface PaperTradingRepository {
    fun observePortfolio(): Flow<Portfolio>
    suspend fun executeTrade(trade: Trade)
}
