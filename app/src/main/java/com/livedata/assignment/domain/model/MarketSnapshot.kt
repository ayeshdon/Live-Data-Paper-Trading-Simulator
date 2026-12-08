package com.livedata.assignment.domain.model

data class MarketSnapshot(
    val candles: List<Candle>,
) {
    init {
        require(candles.isNotEmpty()) { "A market snapshot must contain at least one candle." }
    }

    //get current price
    val currentPrice: Double
        get() = candles.last().close
}
