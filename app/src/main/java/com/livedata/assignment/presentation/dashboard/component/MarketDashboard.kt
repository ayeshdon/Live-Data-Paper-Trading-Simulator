package com.livedata.assignment.presentation.dashboard.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.livedata.assignment.domain.model.MarketSnapshot
import com.livedata.assignment.presentation.dashboard.state.PriceConnectionState
import com.livedata.assignment.ui.theme.MutedText
import com.livedata.assignment.ui.theme.PanelBackground
import com.livedata.assignment.ui.theme.Positive
import com.livedata.assignment.ui.theme.ScreenBackground
import com.livedata.assignment.util.CurrencyFormatter

@Composable
internal fun MarketDashboard(
    market: MarketSnapshot,
    currentPrice: Double,
    connectionState: PriceConnectionState,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(top = 52.dp, bottom = 28.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text(
                    text = "Bitcoin",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Text("BTC / USD  ·  Spot", color = MutedText, fontSize = 13.sp)
            }
            Spacer(modifier = Modifier.weight(1f))
//            Text(
//                text = when (connectionState) {
//                    PriceConnectionState.CONNECTING -> "CONNECTING"
//                    PriceConnectionState.LIVE -> "LIVE"
//                    PriceConnectionState.RECONNECTING -> "RECONNECTING"
//                },
//                color = if (connectionState == PriceConnectionState.LIVE) Positive else MutedText,
//                fontSize = 10.sp,
//                fontWeight = FontWeight.Bold,
//                modifier = Modifier
//                    .background(Color(0xFF12352A), RoundedCornerShape(20.dp))
//                    .padding(horizontal = 10.dp, vertical = 7.dp),
//            )
        }

        Spacer(modifier = Modifier.height(34.dp))
        Text("Live BTC price", color = MutedText, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = CurrencyFormatter.formatUsd(currentPrice),
            color = Color.White,
            fontSize = 38.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = (-1).sp,
        )
        Spacer(modifier = Modifier.height(26.dp))
        Text(
            text = "BTC / USD · 1H",
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.height(14.dp))
        CandleChart(
            candles = market.candles,
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
                .background(PanelBackground, RoundedCornerShape(16.dp))
                .padding(horizontal = 14.dp, vertical = 16.dp),
        )
    }
}
