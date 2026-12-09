package com.livedata.assignment.presentation.model

import androidx.annotation.StringRes


class StringResource(
    @param:StringRes val resId: Int,
    vararg val args: Any,
) : UiText
