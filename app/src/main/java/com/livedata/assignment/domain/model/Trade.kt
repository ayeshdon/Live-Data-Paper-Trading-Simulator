package com.livedata.assignment.domain.model

import java.math.BigDecimal

data class Trade(
    val id: Long = 0,
    val side: TradeSide,
    val btcAmount: BigDecimal,
    val priceUsd: BigDecimal,
    val totalUsd: BigDecimal,
    val executedAtMillis: Long,
)
