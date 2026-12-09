package com.livedata.assignment.domain.model

import java.math.BigDecimal

data class Portfolio(
    val wallet: Wallet,
    val trades: List<Trade>,
) {
    companion object {
        fun initial() = Portfolio(
            wallet = Wallet(
                usdBalance = BigDecimal("10000.00"),
                btcBalance = BigDecimal.ZERO.setScale(8),
            ),
            trades = emptyList(),
        )
    }
}
