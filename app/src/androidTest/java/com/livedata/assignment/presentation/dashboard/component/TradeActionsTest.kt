package com.livedata.assignment.presentation.dashboard.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.filter
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.livedata.assignment.R
import com.livedata.assignment.presentation.model.StringResource
import com.livedata.assignment.presentation.model.UiText
import com.livedata.assignment.presentation.util.asString
import com.livedata.assignment.ui.theme.LiveDataAssignmentNextTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TradeActionsTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun sellingBtc_submitsEnteredAmount_andShowsSuccess() {
        var submittedAmount: String? = null
        var message by mutableStateOf<UiText?>(null)

        composeRule.setContent {
            LiveDataAssignmentNextTheme(dynamicColor = false) {
                TradeActions(
                    isLivePriceAvailable = true,
                    message = message,
                    onBuyUsd = {},
                    onSellBtc = { amount ->
                        submittedAmount = amount
                        message = StringResource(R.string.sell_completed)
                    },
                )
            }
        }

        composeRule.onNodeWithText("BTC amount").performTextInput("0.001")
        composeRule.onAllNodesWithText("Sell BTC")
            .filter(hasClickAction())
            .onFirst()
            .performClick()

        composeRule.runOnIdle {
            assertEquals("0.001", submittedAmount)
        }
        composeRule.onNodeWithText("Sell order completed.")
            .assertIsDisplayed()
    }
}
