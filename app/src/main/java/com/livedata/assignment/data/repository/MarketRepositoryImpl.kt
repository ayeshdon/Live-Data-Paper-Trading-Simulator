package com.livedata.assignment.data.repository

import com.livedata.assignment.data.remote.MarketRemoteDataSource
import com.livedata.assignment.domain.model.Candle
import com.livedata.assignment.domain.model.MarketSnapshot
import com.livedata.assignment.domain.repository.MarketRepository
import javax.inject.Inject

class MarketRepositoryImpl @Inject constructor(
    private val remoteDataSource: MarketRemoteDataSource,
) : MarketRepository {
    override suspend fun getMarketSnapshot(): MarketSnapshot {
        val candles = remoteDataSource.getCandles().map(::toCandle)
        require(candles.isNotEmpty()) { "Binance returned no candlestick data." }
        return MarketSnapshot(candles = candles)
    }

    private fun toCandle(row: List<String>): Candle {
        require(row.size >= 5) { "Binance returned an invalid candlestick." }
        return Candle(
            openTime = row[0].toLongOrNull()
                ?: throw IllegalArgumentException("Invalid candlestick."),
            open = row[1].toMarketNumber("open"),
            high = row[2].toMarketNumber("high"),
            low = row[3].toMarketNumber("low"),
            close = row[4].toMarketNumber("close"),
        )
    }

    private fun String.toMarketNumber(field: String): Double =
        toDoubleOrNull()?.takeIf(Double::isFinite)
            ?: throw IllegalArgumentException("Binance returned an invalid $field value.")
}
