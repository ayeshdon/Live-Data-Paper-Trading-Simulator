package com.livedata.assignment.domain.model

data class MarketSnapshot(
    val candles: List<Candle>,
) {
    init {
        if (candles.isEmpty()) {
            throw IllegalArgumentException("Market snapshot must contain candles")
        }
    }

    //get current price
    val currentPrice: Double
        get() = candles.last().close
}
