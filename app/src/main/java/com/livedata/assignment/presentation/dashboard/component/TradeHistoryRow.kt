package com.livedata.assignment.presentation.dashboard.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource
import com.livedata.assignment.R
import com.livedata.assignment.domain.model.Trade
import com.livedata.assignment.domain.model.TradeSide
import com.livedata.assignment.ui.theme.MutedText
import com.livedata.assignment.ui.theme.Negative
import com.livedata.assignment.ui.theme.PanelBackground
import com.livedata.assignment.ui.theme.Positive
import com.livedata.assignment.util.CurrencyFormatter
import java.text.DateFormat
import java.util.Date

@Composable
internal fun TradeHistoryRow(trade: Trade) {
    val isBuy = trade.side == TradeSide.BUY
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(PanelBackground, RoundedCornerShape(12.dp))
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column {
            Text(
                text = stringResource(if (isBuy) R.string.buy_btc_history else R.string.sell_btc_history),
                color = if (isBuy) Positive else Negative,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT)
                    .format(Date(trade.executedAtMillis)),
                color = MutedText,
                fontSize = 11.sp,
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = stringResource(
                    R.string.btc_quantity,
                    trade.btcAmount.stripTrailingZeros().toPlainString(),
                ),
                color = Color.White,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = CurrencyFormatter.formatUsd(trade.totalUsd),
                color = MutedText,
                fontSize = 12.sp,
            )
        }
    }
}
