package com.livedata.assignment.presentation.dashboard.component

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.livedata.assignment.domain.model.Candle
import com.livedata.assignment.ui.theme.Negative
import com.livedata.assignment.ui.theme.Positive
import kotlin.math.max

@Composable
internal fun CandleChart(candles: List<Candle>, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        if (candles.isEmpty()) return@Canvas
        val minPrice = candles.minOf { it.low }
        val maxPrice = candles.maxOf { it.high }
        val priceRange = (maxPrice - minPrice).takeIf { it > 0.0 } ?: 1.0
        val chartHeight = size.height
        val chartWidth = size.width

        for (gridLine in 0..3) {
            val y = chartHeight * gridLine / 3f
            drawLine(
                color = Color(0xFF283039),
                start = Offset(0f, y),
                end = Offset(chartWidth, y),
                strokeWidth = 1.dp.toPx(),
            )
        }

        val slotWidth = chartWidth / candles.size
        val bodyWidth = max(2.dp.toPx(), slotWidth * 0.52f)
        candles.forEachIndexed { index, candle ->
            val centerX = slotWidth * (index + 0.5f)
            fun yFor(price: Double): Float =
                (maxPrice - price).div(priceRange).toFloat() * chartHeight

            val candleColor = if (candle.close >= candle.open) Positive else Negative
            drawLine(
                color = candleColor,
                start = Offset(centerX, yFor(candle.high)),
                end = Offset(centerX, yFor(candle.low)),
                strokeWidth = 1.dp.toPx(),
            )

            val bodyTop = minOf(yFor(candle.open), yFor(candle.close))
            val bodyBottom = maxOf(yFor(candle.open), yFor(candle.close))
            val bodyHeight = max(2.dp.toPx(), bodyBottom - bodyTop)
            drawRect(
                color = candleColor,
                topLeft = Offset(centerX - bodyWidth / 2, bodyTop),
                size = Size(bodyWidth, bodyHeight),
            )
        }
    }
}
