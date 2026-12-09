package com.livedata.assignment.domain.usecase

import com.livedata.assignment.domain.model.Trade
import com.livedata.assignment.domain.model.TradeSide
import com.livedata.assignment.domain.repository.PaperTradingRepository
import com.livedata.assignment.util.PaperTradingConfig
import java.math.BigDecimal
import java.math.RoundingMode
import javax.inject.Inject

class PlacePaperTradeUseCase @Inject constructor(
    private val paperTradingRepository: PaperTradingRepository,
) {
    suspend operator fun invoke(
        side: TradeSide,
        inputAmount: BigDecimal,
        executionPrice: BigDecimal,
    ) {
        require(inputAmount > BigDecimal.ZERO) { "amount_greater_than_zero" }
        require(executionPrice > BigDecimal.ZERO) { "price_not_available" }

        val btcAmount: BigDecimal
        val totalUsd: BigDecimal
        when (side) {
            TradeSide.BUY -> {
                require(inputAmount.stripTrailingZeros().scale().coerceAtLeast(0) <= PaperTradingConfig.USD_SCALE) {
                    "usd_precision"
                }
                totalUsd = inputAmount.setScale(PaperTradingConfig.USD_SCALE, RoundingMode.UNNECESSARY)
                btcAmount = totalUsd.divide(executionPrice, PaperTradingConfig.BTC_SCALE, RoundingMode.DOWN)
                require(btcAmount > BigDecimal.ZERO) { "buy_amount_too_small" }
            }
            TradeSide.SELL -> {
                require(inputAmount.stripTrailingZeros().scale().coerceAtLeast(0) <= PaperTradingConfig.BTC_SCALE) {
                    "btc_precision"
                }
                btcAmount = inputAmount.stripTrailingZeros()
                totalUsd = btcAmount.multiply(executionPrice)
                    .setScale(PaperTradingConfig.USD_SCALE, RoundingMode.DOWN)
                require(totalUsd > BigDecimal.ZERO) { "sell_amount_too_small" }
            }
        }

        paperTradingRepository.executeTrade(
            Trade(
                side = side,
                btcAmount = btcAmount,
                priceUsd = executionPrice,
                totalUsd = totalUsd,
                executedAtMillis = System.currentTimeMillis(),
            ),
        )
    }
}
