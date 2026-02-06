package com.smsbusapp.ui

import com.smsbusapp.domain.BusLine
import com.smsbusapp.domain.TicketMessage

data class BusLineUi(
    val line: BusLine,
    val isFavorite: Boolean
)

data class MainUiState(
    val favorites: Set<String>,
    val busLines: List<BusLineUi>,
    val tickets: List<TicketMessage>,
    val error: UiError?
)

sealed class UiError {
    data object SmsSendFailed : UiError()
}
