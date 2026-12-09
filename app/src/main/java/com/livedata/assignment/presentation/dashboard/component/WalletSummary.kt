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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.livedata.assignment.R
import com.livedata.assignment.domain.model.Portfolio
import com.livedata.assignment.presentation.model.StringResource
import com.livedata.assignment.presentation.model.UiText
import com.livedata.assignment.presentation.util.asString
import com.livedata.assignment.ui.theme.MutedText
import com.livedata.assignment.ui.theme.PanelBackground
import com.livedata.assignment.util.CurrencyFormatter
import java.math.BigDecimal


@Composable
internal fun WalletSummary(
    portfolio: Portfolio,
    currentPriceUsd: Double,
) {
    val price = BigDecimal.valueOf(currentPriceUsd)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(PanelBackground, RoundedCornerShape(16.dp))
            .padding(16.dp),
    ) {
        Text(
            StringResource(R.string.paper_portfolio).asString(),
            color = Color.White,
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = stringResource(
                R.string.total_value,
                CurrencyFormatter.formatUsd(portfolio.wallet.portfolioValue(price)),
            ),
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            WalletBalance(
                title = StringResource(R.string.usd_wallet).asString(),
                value = CurrencyFormatter.formatUsd(portfolio.wallet.usdBalance),
            )
            WalletBalance(
                title = StringResource(R.string.btc_wallet).asString(),
                value = stringResource(
                    R.string.btc_quantity,
                    portfolio.wallet.btcBalance.stripTrailingZeros().toPlainString(),
                ),
            )
        }
    }
}
