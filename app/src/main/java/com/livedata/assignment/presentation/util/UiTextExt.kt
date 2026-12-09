package com.livedata.assignment.presentation.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.livedata.assignment.presentation.model.DynamicString
import com.livedata.assignment.presentation.model.StringResource
import com.livedata.assignment.presentation.model.UiText


@Composable
fun UiText.asString(): String = when (this) {
    is DynamicString -> value
    is StringResource -> stringResource(resId, *args)
}
