package com.livedata.assignment.data.mapper

import com.livedata.assignment.data.local.table.TradeEntity
import com.livedata.assignment.data.local.table.WalletEntity
import com.livedata.assignment.domain.model.Trade
import com.livedata.assignment.domain.model.TradeSide
import com.livedata.assignment.domain.model.Wallet

object PaperTradingMapper {
    fun toDomain(entity: WalletEntity): Wallet = Wallet(
        usdBalance = entity.usdBalance.toBigDecimal(),
        btcBalance = entity.btcBalance.toBigDecimal(),
    )

    fun toDomain(entity: TradeEntity): Trade = Trade(
        id = entity.id,
        side = TradeSide.valueOf(entity.side),
        btcAmount = entity.btcAmount.toBigDecimal(),
        priceUsd = entity.priceUsd.toBigDecimal(),
        totalUsd = entity.totalUsd.toBigDecimal(),
        executedAtMillis = entity.executedAtMillis,
    )

    fun toEntity(trade: Trade): TradeEntity = TradeEntity(
        side = trade.side.name,
        btcAmount = trade.btcAmount.toPlainString(),
        priceUsd = trade.priceUsd.toPlainString(),
        totalUsd = trade.totalUsd.toPlainString(),
        executedAtMillis = trade.executedAtMillis,
    )
}
