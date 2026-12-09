package com.livedata.assignment.presentation.dashboard.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.livedata.assignment.R
import com.livedata.assignment.presentation.model.StringResource
import com.livedata.assignment.presentation.model.UiText
import com.livedata.assignment.presentation.model.isSuccess
import com.livedata.assignment.presentation.util.asString
import com.livedata.assignment.ui.theme.MutedText
import com.livedata.assignment.ui.theme.Negative
import com.livedata.assignment.ui.theme.Positive


@Composable
internal fun TradeActions(
    isLivePriceAvailable: Boolean,
    message: UiText?,
    onBuyUsd: (String) -> Unit,
    onSellBtc: (String) -> Unit,
) {
    var buyAmount by remember { mutableStateOf("") }
    var sellAmount by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            StringResource(R.string.paper_trade).asString(),
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TradeOrderInput(
                title = StringResource(R.string.buy_with_usd).asString(),
                amount = buyAmount,
                placeholder = StringResource(R.string.usd_amount).asString(),
                modifier = Modifier.weight(1f),
                onAmountChange = { buyAmount = it },
                onSubmit = { onBuyUsd(buyAmount) },
                buttonLabel = StringResource(R.string.buy_btc).asString(),
                buttonColor = Positive,
                enabled = isLivePriceAvailable,
            )
            TradeOrderInput(
                title = StringResource(R.string.sell_btc).asString(),
                amount = sellAmount,
                placeholder = StringResource(R.string.btc_amount_input).asString(),
                modifier = Modifier.weight(1f),
                onAmountChange = { sellAmount = it },
                onSubmit = { onSellBtc(sellAmount) },
                buttonLabel = StringResource(R.string.sell_btc_button).asString(),
                buttonColor = Negative,
                enabled = isLivePriceAvailable,
            )
        }
        if (!isLivePriceAvailable) {
            Text(
                StringResource(R.string.wait_for_live_price).asString(),
                color = MutedText,
                fontSize = 12.sp,
            )
        }
        message?.let {
            Text(
                text = it.asString(),
                color = if (it.isSuccess) Positive else MutedText,
                fontSize = 13.sp,
            )
        }
    }
}
