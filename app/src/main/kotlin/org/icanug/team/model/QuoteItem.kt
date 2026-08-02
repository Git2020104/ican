package org.icanug.team.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class QuoteItem(
    @DrawableRes val imageRes: Int,
    @StringRes val quote: Int,
    @StringRes val reference: Int
)