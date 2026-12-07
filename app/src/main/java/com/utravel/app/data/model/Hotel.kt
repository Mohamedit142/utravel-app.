package com.utravel.app.data.model

import java.util.UUID

enum class HotelAmenity(val displayName: String) {
    WIFI("Free Wi-Fi"),
    POOL("Pool"),
    BREAKFAST("Breakfast Included"),
    GYM("Fitness Center"),
    SPA("Spa"),
    AIRPORT_SHUTTLE("Airport Shuttle")
}

data class RoomType(
    val id: String = UUID.randomUUID().toString(),
    val name: String,              // e.g., "Deluxe Ocean View King"
    val maxGuests: Int,
    val pricePerNight: Double,
    val bedDescription: String     // e.g., "1 King Bed"
)

data class Hotel(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val city: String,
    val country: String,
    val address: String,
    val starRating: Int,           // 1 to 5
    val guestScore: Double,        // e.g., 9.2
    val reviewCount: Int,
    val imageUrl: String,
    val description: String,
    val amenities: List<HotelAmenity>,
    val roomTypes: List<RoomType>
) {
    val startingPricePerNight: Double
        get() = roomTypes.minOfOrNull { it.pricePerNight } ?: 0.0
}
