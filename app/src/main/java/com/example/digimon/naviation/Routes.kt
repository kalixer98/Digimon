package com.example.digimon.naviation

import kotlinx.serialization.Serializable

@Serializable
sealed class Route {
    data object List : Route()

    data class Details(val name: String) : Route()
}