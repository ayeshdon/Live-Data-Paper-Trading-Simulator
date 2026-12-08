package com.livedata.assignment.data.repository

import com.livedata.assignment.data.remote.MarketRemoteDataSource
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class MarketRepositoryImplTest {
    @Test
    fun `getMarketSnapshot maps Binance candle data`() = runBlocking {
        val repository = MarketRepositoryImpl(
            remoteDataSource = FakeMarketRemoteDataSource(),
        )

        val snapshot = repository.getMarketSnapshot()

        assertEquals(1, snapshot.candles.size)
        assertEquals(1_700_000_000_000L, snapshot.candles.single().openTime)
        assertEquals(42_000.0, snapshot.candles.single().open, 0.0)
        assertEquals(42_500.0, snapshot.currentPrice, 0.0)
    }

    @Test
    fun `getMarketSnapshot rejects invalid numeric data`() {
        val repository = MarketRepositoryImpl(
            remoteDataSource = FakeMarketRemoteDataSource(candleOpen = "not-a-price"),
        )

        assertThrows(IllegalArgumentException::class.java) {
            runBlocking { repository.getMarketSnapshot() }
        }
    }

    private class FakeMarketRemoteDataSource(
        private val candleOpen: String = "42000.0",
    ) : MarketRemoteDataSource {
        override suspend fun getCandles(): List<List<String>> = listOf(
            listOf(
                "1700000000000",
                candleOpen,
                "43000.0",
                "41000.0",
                "42500.0",
            ),
        )
    }
}
