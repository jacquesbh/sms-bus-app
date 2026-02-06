package com.smsbusapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.smsbusapp.data.AppContainer
import com.smsbusapp.domain.BusOrdering
import com.smsbusapp.domain.SmsConfig
import com.smsbusapp.domain.SmsFormatter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val container: AppContainer
) : ViewModel() {
    private val errorState = MutableStateFlow<UiError?>(null)

    val uiState: StateFlow<MainUiState> = combine(
        container.favoritesRepository.favorites,
        container.ticketRepository.tickets,
        errorState
    ) { favorites, tickets, error ->
        val orderedLines = BusOrdering.orderLines(container.busCatalog.lines, favorites)
        MainUiState(
            favorites = favorites,
            busLines = orderedLines.map { BusLineUi(it, favorites.contains(it.number)) },
            tickets = tickets,
            error = error
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        MainUiState(
            favorites = emptySet(),
            busLines = container.busCatalog.lines.map { BusLineUi(it, false) },
            tickets = emptyList(),
            error = null
        )
    )

    fun toggleFavorite(lineNumber: String) {
        viewModelScope.launch {
            container.favoritesRepository.toggleFavorite(lineNumber)
        }
    }

    fun sendTickets(lineNumber: String, quantity: Int) {
        viewModelScope.launch {
            errorState.update { null }
            val safeQuantity = quantity.coerceIn(1, SmsConfig.maxTickets)
            val message = SmsFormatter.formatBusTicket(lineNumber)
            runCatching {
                container.smsSender.sendTickets(
                    shortCode = SmsConfig.shortCode,
                    message = message,
                    quantity = safeQuantity
                )
            }.onFailure {
                errorState.update { UiError.SmsSendFailed }
            }
        }
    }

    fun removeTicket(id: String) {
        viewModelScope.launch {
            container.ticketRepository.removeTicket(id)
        }
    }

    class Factory(private val container: AppContainer) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return MainViewModel(container) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
