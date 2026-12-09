package com.livedata.assignment.presentation.dashboard.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.livedata.assignment.R
import com.livedata.assignment.presentation.model.StringResource
import com.livedata.assignment.presentation.model.UiText
import com.livedata.assignment.presentation.util.asString
import com.livedata.assignment.ui.theme.MutedText
import com.livedata.assignment.ui.theme.Positive
import com.livedata.assignment.ui.theme.ScreenBackground


@Composable
internal fun ErrorContent(message: UiText, onRetry: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .padding(28.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = StringResource(R.string.market_data_unavailable_title).asString(),
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = message.asString(), color = MutedText, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = Positive),
            ) {
                Text(
                    StringResource(R.string.try_again).asString(),
                    color = ScreenBackground,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}
