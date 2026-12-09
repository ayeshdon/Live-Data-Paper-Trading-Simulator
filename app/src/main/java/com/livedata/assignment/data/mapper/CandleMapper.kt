package com.livedata.assignment.data.mapper

import com.livedata.assignment.domain.model.Candle

object CandleMapper {
    fun fromBinanceRow(row: List<String>): Candle {
        if (row.size < MIN_CANDLE_FIELDS) invalidCandle()

        return Candle(
            openTime = row[OPEN_TIME_INDEX].toLongOrNull()
                ?: invalidCandle(),
            open = row[OPEN_INDEX].toMarketNumber(),
            high = row[HIGH_INDEX].toMarketNumber(),
            low = row[LOW_INDEX].toMarketNumber(),
            close = row[CLOSE_INDEX].toMarketNumber(),
        )
    }

    private fun String.toMarketNumber(): Double =
        toDoubleOrNull()?.takeIf(Double::isFinite)
            ?: invalidCandle()

    private fun invalidCandle(): Nothing =
        throw IllegalArgumentException("Invalid candle data")

    private const val MIN_CANDLE_FIELDS = 5
    private const val OPEN_TIME_INDEX = 0
    private const val OPEN_INDEX = 1
    private const val HIGH_INDEX = 2
    private const val LOW_INDEX = 3
    private const val CLOSE_INDEX = 4
}
