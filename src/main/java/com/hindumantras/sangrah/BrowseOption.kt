package com.hindumantras.sangrah

import androidx.annotation.DrawableRes

data class BrowseOption(
    val id: String,
    val name: String,          // used as the next screen's title
    val label: String,         // short label shown on the Home card
    @DrawableRes val iconRes: Int,
    val description: String
)
