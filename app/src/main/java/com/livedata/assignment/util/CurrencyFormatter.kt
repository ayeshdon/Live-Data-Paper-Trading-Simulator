package com.livedata.assignment.util

import java.text.NumberFormat
import java.util.Locale

object CurrencyFormatter {
    fun formatUsd(value: Double): String =
        NumberFormat.getCurrencyInstance(Locale.US).apply {
            maximumFractionDigits = 2
            minimumFractionDigits = 2
        }.format(value)
}
