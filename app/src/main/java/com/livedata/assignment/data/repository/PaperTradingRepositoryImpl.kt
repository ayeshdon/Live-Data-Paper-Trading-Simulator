package com.livedata.assignment.data.repository

import com.livedata.assignment.data.local.DatabaseTransactionRunner
import com.livedata.assignment.data.local.dao.PaperTradingDao
import com.livedata.assignment.data.local.table.WalletEntity
import com.livedata.assignment.data.mapper.PaperTradingMapper
import com.livedata.assignment.domain.model.Portfolio
import com.livedata.assignment.domain.model.Trade
import com.livedata.assignment.domain.model.TradeSide
import com.livedata.assignment.domain.repository.PaperTradingRepository
import com.livedata.assignment.util.PaperTradingConfig
import java.math.BigDecimal
import java.math.RoundingMode
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.emitAll

class PaperTradingRepositoryImpl @Inject constructor(
    private val transactionRunner: DatabaseTransactionRunner,
    private val dao: PaperTradingDao,
) : PaperTradingRepository {
    override fun observePortfolio(): Flow<Portfolio> = flow {
        dao.insertWalletIfMissing(WalletEntity())
        emitAll(
            combine(dao.observeWallet(), dao.observeTrades()) { walletEntity, trades ->
                val wallet = walletEntity
                    ?: error("wallet_missing")
                Portfolio(
                    wallet = PaperTradingMapper.toDomain(wallet),
                    trades = trades.map(PaperTradingMapper::toDomain),
                )
            },
        )
    }

    override suspend fun executeTrade(trade: Trade) {
        transactionRunner.run {
            dao.insertWalletIfMissing(WalletEntity())
            val wallet = dao.getWallet()
                ?: error("wallet_missing")
            val usd = wallet.usdBalance.toBigDecimal()
            val btc = wallet.btcBalance.toBigDecimal()

            val updatedWallet = when (trade.side) {
                TradeSide.BUY -> {
                    require(usd >= trade.totalUsd) { "insufficient_usd" }
                    wallet.copy(
                        usdBalance = usd.subtract(trade.totalUsd)
                            .setScale(PaperTradingConfig.USD_SCALE, RoundingMode.UNNECESSARY).toPlainString(),
                        btcBalance = btc.add(trade.btcAmount)
                            .setScale(PaperTradingConfig.BTC_SCALE, RoundingMode.DOWN).toPlainString(),
                    )
                }
                TradeSide.SELL -> {
                    require(btc >= trade.btcAmount) { "insufficient_btc" }
                    wallet.copy(
                        usdBalance = usd.add(trade.totalUsd)
                            .setScale(PaperTradingConfig.USD_SCALE, RoundingMode.UNNECESSARY).toPlainString(),
                        btcBalance = btc.subtract(trade.btcAmount)
                            .setScale(PaperTradingConfig.BTC_SCALE, RoundingMode.DOWN).toPlainString(),
                    )
                }
            }

            dao.updateWallet(updatedWallet)
            dao.insertTrade(PaperTradingMapper.toEntity(trade))
        }
    }
}
