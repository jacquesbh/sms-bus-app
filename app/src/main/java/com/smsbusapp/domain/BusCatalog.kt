package com.smsbusapp.domain

object BusCatalog {
    val lines: List<BusLine> = listOf(
        BusLine(
            number = "12",
            colorHex = "#E53935",
            destinations = listOf(
                BusDestination("Porte d'Auteuil", "Vers Porte d'Auteuil"),
                BusDestination("Porte d'Ivry", "Vers Porte d'Ivry")
            )
        ),
        BusLine(
            number = "24",
            colorHex = "#8E24AA",
            destinations = listOf(
                BusDestination("Saint-Germain", "Vers Saint-Germain"),
                BusDestination("Gare d'Austerlitz", "Vers Gare d'Austerlitz")
            )
        ),
        BusLine(
            number = "68",
            colorHex = "#FDD835",
            destinations = listOf(
                BusDestination("Chatelet", "Vers Chatelet"),
                BusDestination("Porte de Vanves", "Vers Porte de Vanves")
            )
        ),
        BusLine(
            number = "72",
            colorHex = "#26A69A",
            destinations = listOf(
                BusDestination("Parc de Saint-Cloud", "Vers Parc de Saint-Cloud"),
                BusDestination("Hotel de Ville", "Vers Hotel de Ville")
            )
        ),
        BusLine(
            number = "80",
            colorHex = "#FB8C00",
            destinations = listOf(
                BusDestination("Porte de Versailles", "Vers Porte de Versailles"),
                BusDestination("Mairie du 18e", "Vers Mairie du 18e")
            )
        ),
        BusLine(
            number = "126",
            colorHex = "#4FC3F7",
            destinations = listOf(
                BusDestination("Porte de Saint-Cloud", "Vers Porte de Saint-Cloud"),
                BusDestination("Mairie d'Issy", "Vers Mairie d'Issy")
            )
        ),
        BusLine(
            number = "178",
            colorHex = "#5C6BC0",
            destinations = listOf(
                BusDestination("La Defense", "Vers La Defense"),
                BusDestination("Orly Ouest", "Vers Orly Ouest")
            )
        ),
        BusLine(
            number = "183",
            colorHex = "#43A047",
            destinations = listOf(
                BusDestination("Porte de Choisy", "Vers Porte de Choisy"),
                BusDestination("Orly Sud", "Vers Orly Sud")
            )
        )
    )
}
