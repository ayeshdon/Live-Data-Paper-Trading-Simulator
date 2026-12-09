package com.livedata.assignment.domain.usecase

import com.livedata.assignment.domain.model.Portfolio
import com.livedata.assignment.domain.model.Trade
import com.livedata.assignment.domain.model.TradeSide
import com.livedata.assignment.domain.repository.PaperTradingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.math.BigDecimal

class PlacePaperTradeUseCaseTest {
    @Test
    fun `buy calculates BTC quantity at captured live price`() = runBlocking {
        val repository = FakePaperTradingRepository()

        PlacePaperTradeUseCase(repository)(
            side = TradeSide.BUY,
            inputAmount = BigDecimal("100.00"),
            executionPrice = BigDecimal("30000.00"),
        )

        val trade = requireNotNull(repository.executedTrade)
        assertEquals(TradeSide.BUY, trade.side)
        assertEquals(BigDecimal("0.00333333"), trade.btcAmount)
        assertEquals(BigDecimal("100.00"), trade.totalUsd)
        assertEquals(BigDecimal("30000.00"), trade.priceUsd)
    }

    @Test
    fun `sell calculates USD proceeds and rounds down to cents`() = runBlocking {
        val repository = FakePaperTradingRepository()

        PlacePaperTradeUseCase(repository)(
            side = TradeSide.SELL,
            inputAmount = BigDecimal("0.00123456"),
            executionPrice = BigDecimal("30000.123"),
        )

        val trade = requireNotNull(repository.executedTrade)
        assertEquals(TradeSide.SELL, trade.side)
        assertEquals(BigDecimal("0.00123456"), trade.btcAmount)
        assertEquals(BigDecimal("37.03"), trade.totalUsd)
    }

    @Test
    fun `throws validation violation before persisting order`() {
        val repository = FakePaperTradingRepository()

        val error = assertThrows(IllegalArgumentException::class.java) {
            runBlocking {
                PlacePaperTradeUseCase(repository)(
                    side = TradeSide.BUY,
                    inputAmount = BigDecimal.ZERO,
                    executionPrice = BigDecimal("30000"),
                )
            }
        }
        assertEquals("amount_greater_than_zero", error.message)
        assertEquals(null, repository.executedTrade)
    }

    @Test
    fun `rejects invalid execution price before persisting order`() {
        val repository = FakePaperTradingRepository()

        assertValidationFailure(
            repository = repository,
            side = TradeSide.BUY,
            amount = BigDecimal("10.00"),
            price = BigDecimal.ZERO,
            expectedMessage = "price_not_available",
        )
    }

    @Test
    fun `rejects buy amount with more than two decimal places`() {
        assertValidationFailure(
            side = TradeSide.BUY,
            amount = BigDecimal("10.001"),
            price = BigDecimal("30000"),
            expectedMessage = "usd_precision",
        )
    }

    @Test
    fun `rejects sell amount with more than eight decimal places`() {
        assertValidationFailure(
            side = TradeSide.SELL,
            amount = BigDecimal("0.000000001"),
            price = BigDecimal("30000"),
            expectedMessage = "btc_precision",
        )
    }

    @Test
    fun `rejects buy order too small to produce BTC`() {
        assertValidationFailure(
            side = TradeSide.BUY,
            amount = BigDecimal("0.01"),
            price = BigDecimal("300000000"),
            expectedMessage = "buy_amount_too_small",
        )
    }

    @Test
    fun `rejects sell order that rounds to zero USD`() {
        assertValidationFailure(
            side = TradeSide.SELL,
            amount = BigDecimal("0.00000001"),
            price = BigDecimal("1"),
            expectedMessage = "sell_amount_too_small",
        )
    }

    @Test
    fun `buy amount accepts trailing zeros within precision`() = runBlocking {
        val repository = FakePaperTradingRepository()

        PlacePaperTradeUseCase(repository)(
            side = TradeSide.BUY,
            inputAmount = BigDecimal("10.000"),
            executionPrice = BigDecimal("100"),
        )

        assertEquals(BigDecimal("10.00"), requireNotNull(repository.executedTrade).totalUsd)
    }

    private fun assertValidationFailure(
        repository: FakePaperTradingRepository = FakePaperTradingRepository(),
        side: TradeSide,
        amount: BigDecimal,
        price: BigDecimal,
        expectedMessage: String,
    ) {
        val error = assertThrows(IllegalArgumentException::class.java) {
            runBlocking {
                PlacePaperTradeUseCase(repository)(side, amount, price)
            }
        }
        assertEquals(expectedMessage, error.message)
        assertEquals(null, repository.executedTrade)
    }

    private class FakePaperTradingRepository : PaperTradingRepository {
        var executedTrade: Trade? = null

        override fun observePortfolio(): Flow<Portfolio> = emptyFlow()

        override suspend fun executeTrade(trade: Trade) {
            executedTrade = trade
        }
    }
}
