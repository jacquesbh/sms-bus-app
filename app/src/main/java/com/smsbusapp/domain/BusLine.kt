package com.smsbusapp.domain

data class BusLine(
    val number: String,
    val colorHex: String,
    val destinations: List<BusDestination>
)
