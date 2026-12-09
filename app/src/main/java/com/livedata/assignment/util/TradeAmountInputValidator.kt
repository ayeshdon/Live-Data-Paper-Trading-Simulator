package com.livedata.assignment.util

object TradeAmountInputValidator {
    private val amountPattern = Regex("^\\d{0,12}(\\.\\d{0,8})?$")

    fun isValid(input: String): Boolean =
        input.isEmpty() || amountPattern.matches(input)
}
