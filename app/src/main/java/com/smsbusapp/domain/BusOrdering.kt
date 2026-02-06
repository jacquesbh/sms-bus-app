package com.smsbusapp.domain

object BusOrdering {
    fun orderLines(lines: List<BusLine>, favorites: Set<String>): List<BusLine> {
        val sorted = lines.sortedWith(compareBy { it.number.toIntOrNull() ?: Int.MAX_VALUE })
        val (favoriteLines, rest) = sorted.partition { favorites.contains(it.number) }
        return favoriteLines + rest
    }
}
