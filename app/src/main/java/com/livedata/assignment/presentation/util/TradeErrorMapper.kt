package com.livedata.assignment.presentation.util

import com.livedata.assignment.R
import com.livedata.assignment.presentation.model.StringResource
import com.livedata.assignment.presentation.model.UiText


object TradeErrorMapper {
    fun map(error: Throwable): StringResource? =
        when (error.message) {
            "amount_greater_than_zero" -> R.string.amount_greater_than_zero
            "price_not_available" -> R.string.price_not_available
            "usd_precision" -> R.string.usd_precision
            "btc_precision" -> R.string.btc_precision
            "buy_amount_too_small" -> R.string.buy_amount_too_small
            "sell_amount_too_small" -> R.string.sell_amount_too_small
            "insufficient_usd" -> R.string.insufficient_usd
            "insufficient_btc" -> R.string.insufficient_btc
            "wallet_missing" -> R.string.wallet_missing
            else -> null
        }?.let(::StringResource)
}
