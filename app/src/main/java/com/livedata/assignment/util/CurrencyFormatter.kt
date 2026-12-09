package com.livedata.assignment.util

import java.text.NumberFormat
import java.math.BigDecimal
import java.util.Locale

object CurrencyFormatter {
    fun formatUsd(value: Double): String =
        NumberFormat.getCurrencyInstance(Locale.US).apply {
            maximumFractionDigits = 2
            minimumFractionDigits = 2
        }.format(value)

    fun formatUsd(value: BigDecimal): String =
        NumberFormat.getCurrencyInstance(Locale.US).apply {
            maximumFractionDigits = 2
            minimumFractionDigits = 2
        }.format(value)
}
