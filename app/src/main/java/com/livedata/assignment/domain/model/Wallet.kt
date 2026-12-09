package com.livedata.assignment.domain.model

import java.math.BigDecimal

data class Wallet(
    val usdBalance: BigDecimal,
    val btcBalance: BigDecimal,
) {
    fun portfolioValue(currentPrice: BigDecimal): BigDecimal =
        usdBalance + btcBalance.multiply(currentPrice)
}
