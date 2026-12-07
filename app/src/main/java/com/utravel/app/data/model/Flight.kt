package com.utravel.app.data.model

import java.time.Duration
import java.time.LocalDateTime
import java.util.UUID
import kotlin.math.max

enum class CabinClass(val displayName: String, val priceMultiplier: Double) {
    ECONOMY("Economy", 1.0),
    BUSINESS("Business", 2.4),
    FIRST("First Class", 4.0)
}

data class Airport(
    val id: String,          // IATA code, e.g., "DXB"
    val city: String,        // e.g., "Dubai"
    val name: String,        // e.g., "Dubai International Airport"
    val country: String      // e.g., "United Arab Emirates"
) {
    val displayTitle: String
        get() = "$city ($id)"
}

data class Flight(
    val id: String = UUID.randomUUID().toString(),
    val airline: String,
    val flightNumber: String,
    val origin: Airport,
    val destination: Airport,
    val departureTime: LocalDateTime,
    val arrivalTime: LocalDateTime,
    val basePrice: Double,
    val stops: Int
) {
    val durationFormatted: String
        get() {
            val duration = Duration.between(departureTime, arrivalTime)
            val hours = duration.toHours()
            val minutes = duration.toMinutes() % 60
            return "${hours}h ${minutes}m"
        }

    val stopsLabel: String
        get() = if (stops == 0) "Nonstop" else "$stops Stop${if (stops > 1) "s" else ""}"

    fun priceFor(cabin: CabinClass, passengers: Int): Double {
        return basePrice * cabin.priceMultiplier * max(1, passengers)
    }
}
