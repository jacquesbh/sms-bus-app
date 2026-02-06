package com.smsbusapp.ui.components

private val busRegex = Regex("bus\\s*(\\d+)", RegexOption.IGNORE_CASE)

fun extractBusNumber(body: String): String? {
    return busRegex.find(body)?.groupValues?.getOrNull(1)
}
