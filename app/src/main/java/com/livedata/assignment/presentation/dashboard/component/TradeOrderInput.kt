package com.livedata.assignment.presentation.dashboard.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.livedata.assignment.ui.theme.MutedText
import com.livedata.assignment.ui.theme.PanelBackground
import com.livedata.assignment.util.TradeAmountInputValidator

@Composable
internal fun TradeOrderInput(
    title: String,
    amount: String,
    placeholder: String,
    modifier: Modifier,
    onAmountChange: (String) -> Unit,
    onSubmit: () -> Unit,
    buttonLabel: String,
    buttonColor: Color,
    enabled: Boolean,
) {
    Column(
        modifier = modifier
            .background(PanelBackground, RoundedCornerShape(14.dp))
            .padding(12.dp),
    ) {
        Text(title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = amount,
            onValueChange = { input ->
                if (TradeAmountInputValidator.isValid(input)) onAmountChange(input)
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder, fontSize = 12.sp) },
            singleLine = true,
            enabled = enabled,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = buttonColor,
                unfocusedBorderColor = MutedText,
                focusedPlaceholderColor = MutedText,
                unfocusedPlaceholderColor = MutedText,
                disabledTextColor = MutedText,
                disabledBorderColor = MutedText,
            ),
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onSubmit,
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = buttonColor,
                disabledContainerColor = buttonColor.copy(alpha = 0.35f),
            ),
        ) {
            Text(buttonLabel, color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}
