package com.livedata.assignment.presentation.model

import com.livedata.assignment.R


val UiText.isSuccess: Boolean
    get() = this is StringResource &&
        (resId == R.string.buy_completed || resId == R.string.sell_completed)
