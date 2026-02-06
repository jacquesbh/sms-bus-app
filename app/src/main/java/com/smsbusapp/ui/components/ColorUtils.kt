package com.smsbusapp.ui.components

import androidx.compose.ui.graphics.Color

fun parseColor(hex: String): Color {
    return runCatching {
        Color(android.graphics.Color.parseColor(hex))
    }.getOrElse {
        Color(0xFF9E9E9E)
    }
}
