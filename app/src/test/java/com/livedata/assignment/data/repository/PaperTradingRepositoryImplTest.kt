package com.livedata.assignment.data.repository

import com.livedata.assignment.data.local.DatabaseTransactionRunner
import com.livedata.assignment.data.local.dao.PaperTradingDao
import com.livedata.assignment.data.local.table.TradeEntity
import com.livedata.assignment.data.local.table.WalletEntity
import com.livedata.assignment.domain.model.Trade
import com.livedata.assignment.domain.model.TradeSide
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.math.BigDecimal

class PaperTradingRepositoryImplTest {
    @Test
    fun `buy atomically updates USD and BTC balances and records trade`() = runBlocking {
        val dao = FakePaperTradingDao()
        val transactionRunner = ImmediateTransactionRunner()
        val repository = PaperTradingRepositoryImpl(transactionRunner, dao)

        repository.executeTrade(
            trade(
                side = TradeSide.BUY,
                btcAmount = "0.00333333",
                priceUsd = "30000.00",
                totalUsd = "100.00",
            ),
        )

        assertEquals("9900.00", dao.wallet.value?.usdBalance)
        assertEquals("0.00333333", dao.wallet.value?.btcBalance)
        assertEquals(1, dao.trades.value.size)
        assertEquals(1, transactionRunner.transactionCount)
    }

    @Test
    fun `sell atomically updates balances and records trade`() = runBlocking {
        val dao = FakePaperTradingDao(
            initialWallet = WalletEntity(usdBalance = "100.00", btcBalance = "0.01000000"),
        )
        val repository = PaperTradingRepositoryImpl(ImmediateTransactionRunner(), dao)

        repository.executeTrade(
            trade(
                side = TradeSide.SELL,
                btcAmount = "0.00400000",
                priceUsd = "30000.00",
                totalUsd = "120.00",
            ),
        )

        assertEquals("220.00", dao.wallet.value?.usdBalance)
        assertEquals("0.00600000", dao.wallet.value?.btcBalance)
        assertEquals(1, dao.trades.value.size)
    }

    @Test
    fun `insufficient USD does not update wallet or insert trade`() = runBlocking {
        val dao = FakePaperTradingDao(
            initialWallet = WalletEntity(usdBalance = "50.00", btcBalance = "0.00000000"),
        )
        val repository = PaperTradingRepositoryImpl(ImmediateTransactionRunner(), dao)

        val error = assertThrows(IllegalArgumentException::class.java) {
            runBlocking {
                repository.executeTrade(
                    trade(
                        side = TradeSide.BUY,
                        btcAmount = "0.00333333",
                        priceUsd = "30000.00",
                        totalUsd = "100.00",
                    ),
                )
            }
        }

        assertEquals("insufficient_usd", error.message)
        assertEquals("50.00", dao.wallet.value?.usdBalance)
        assertEquals(0, dao.trades.value.size)
    }

    @Test
    fun `insufficient BTC does not update wallet or insert trade`() = runBlocking {
        val dao = FakePaperTradingDao(
            initialWallet = WalletEntity(usdBalance = "100.00", btcBalance = "0.00100000"),
        )
        val repository = PaperTradingRepositoryImpl(ImmediateTransactionRunner(), dao)

        val error = assertThrows(IllegalArgumentException::class.java) {
            runBlocking {
                repository.executeTrade(
                    trade(
                        side = TradeSide.SELL,
                        btcAmount = "0.00200000",
                        priceUsd = "30000.00",
                        totalUsd = "60.00",
                    ),
                )
            }
        }

        assertEquals("insufficient_btc", error.message)
        assertEquals("100.00", dao.wallet.value?.usdBalance)
        assertEquals("0.00100000", dao.wallet.value?.btcBalance)
        assertEquals(0, dao.trades.value.size)
    }

    private fun trade(
        side: TradeSide,
        btcAmount: String,
        priceUsd: String,
        totalUsd: String,
    ) = Trade(
        side = side,
        btcAmount = BigDecimal(btcAmount),
        priceUsd = BigDecimal(priceUsd),
        totalUsd = BigDecimal(totalUsd),
        executedAtMillis = 1L,
    )

    private class ImmediateTransactionRunner : DatabaseTransactionRunner {
        var transactionCount = 0

        override suspend fun run(block: suspend () -> Unit) {
            transactionCount++
            block()
        }
    }

    private class FakePaperTradingDao(
        initialWallet: WalletEntity? = null,
    ) : PaperTradingDao {
        val wallet = MutableStateFlow(initialWallet)
        val trades = MutableStateFlow<List<TradeEntity>>(emptyList())

        override suspend fun getWallet(id: Int): WalletEntity? = wallet.value

        override fun observeWallet(id: Int): Flow<WalletEntity?> = wallet

        override suspend fun insertWalletIfMissing(wallet: WalletEntity) {
            if (this.wallet.value == null) this.wallet.value = wallet
        }

        override suspend fun updateWallet(wallet: WalletEntity) {
            this.wallet.value = wallet
        }

        override suspend fun insertTrade(trade: TradeEntity) {
            trades.value = trades.value + trade.copy(id = trades.value.size + 1L)
        }

        override fun observeTrades(): Flow<List<TradeEntity>> = trades
    }
}
