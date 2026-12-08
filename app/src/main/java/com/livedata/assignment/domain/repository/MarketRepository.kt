package com.livedata.assignment.domain.repository

import com.livedata.assignment.domain.model.MarketSnapshot

interface MarketRepository {
    suspend fun getMarketSnapshot(): MarketSnapshot
}
