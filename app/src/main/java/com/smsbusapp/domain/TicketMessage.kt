package com.smsbusapp.domain

import kotlinx.serialization.Serializable

@Serializable
data class TicketMessage(
    val id: String,
    val sender: String,
    val body: String,
    val receivedAt: Long
)
