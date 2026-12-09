package com.livedata.assignment.data.repository

import com.livedata.assignment.data.mapper.CandleMapper
import com.livedata.assignment.data.remote.MarketRemoteDataSource
import com.livedata.assignment.domain.model.MarketSnapshot
import com.livedata.assignment.domain.repository.MarketRepository
import javax.inject.Inject

class MarketRepositoryImpl @Inject constructor(
    private val remoteDataSource: MarketRemoteDataSource,
) : MarketRepository {
    override suspend fun getMarketSnapshot(): MarketSnapshot {
        val candles = remoteDataSource.getCandles().map(CandleMapper::fromBinanceRow)
        if (candles.isEmpty()) {
            throw IllegalArgumentException("Market response contains no candles")
        }
        return MarketSnapshot(candles = candles)
    }
}
