package com.livedata.assignment.presentation.dashboard.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.livedata.assignment.R
import com.livedata.assignment.domain.model.Trade
import com.livedata.assignment.presentation.model.StringResource
import com.livedata.assignment.presentation.model.UiText
import com.livedata.assignment.presentation.util.asString
import com.livedata.assignment.ui.theme.MutedText


@Composable
internal fun TradeHistory(trades: List<Trade>) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            StringResource(R.string.trade_history).asString(),
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
        )
        if (trades.isEmpty()) {
            Text(
                StringResource(R.string.empty_trade_history).asString(),
                color = MutedText,
                fontSize = 13.sp,
            )
        } else {
            trades.take(MAX_VISIBLE_TRADES).forEach { trade ->
                TradeHistoryRow(trade)
            }
        }
    }
}

private const val MAX_VISIBLE_TRADES = 20
