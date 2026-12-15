package com.lucasdev.proxi.navigation

import kotlinx.serialization.Serializable

@Serializable
object SplashRoute

@Serializable
object LoginRoute

@Serializable
object RegisterRoute

@Serializable
object MainRoute

@Serializable
data class CreateReminderRoute(
    val placeName: String?,
    val radius: Float,
    val lat: Double,
    val lng: Double
)