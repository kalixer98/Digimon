package com.example.digimon.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Route(val route: String) {
    data object List : Route("list")

    data class Details(val name: String) : Route("details")
}