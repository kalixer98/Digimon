package com.example.digimon.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Route(val route: String) {
    @Serializable
    data object List : Route("list")
    @Serializable
    data class Details(val name: String) : Route("details")
}