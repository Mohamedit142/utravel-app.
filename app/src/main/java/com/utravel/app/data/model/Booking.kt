package com.utravel.app.data.model

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import java.util.UUID
import kotlin.math.max

enum class BookingType(val displayName: String) {
    FLIGHT("Flight"),
    HOTEL("Hotel")
}

enum class BookingStatus(val displayName: String) {
    CONFIRMED("Confirmed"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled")
}

data class FlightBookingDetails(
    val flight: Flight,
    val cabinClass: CabinClass,
    val passengerCount: Int,
    val seatNumbers: List<String>
)

data class HotelBookingDetails(
    val hotel: Hotel,
    val selectedRoom: RoomType,
    val checkInDate: LocalDate,
    val checkOutDate: LocalDate,
    val guestCount: Int
) {
    val nights: Int
        get() {
            val days = ChronoUnit.DAYS.between(checkInDate, checkOutDate).toInt()
            return max(1, days)
        }
}

data class Booking(
    val id: String = UUID.randomUUID().toString(),
    val referenceCode: String,          // e.g., "UT-84920"
    val type: BookingType,
    val status: BookingStatus = BookingStatus.CONFIRMED,
    val bookedAt: LocalDateTime = LocalDateTime.now(),
    val primaryTravelerName: String,

    // Pricing & Travel Reward Redemption
    val subtotalAmount: Double,
    val travelPointsRedeemed: Int,
    val discountAmount: Double,
    val finalTotalPaid: Double,

    // Specific payload (one will be populated based on `type`)
    val flightDetails: FlightBookingDetails? = null,
    val hotelDetails: HotelBookingDetails? = null
) {
    val title: String
        get() = when (type) {
            BookingType.FLIGHT -> flightDetails?.let {
                "${it.flight.origin.id} → ${it.flight.destination.id}"
            } ?: "Flight Booking"
            BookingType.HOTEL -> hotelDetails?.hotel?.name ?: "Hotel Booking"
        }

    val subtitle: String
        get() = when (type) {
            BookingType.FLIGHT -> flightDetails?.let {
                "${it.flight.airline} • ${it.cabinClass.displayName}"
            } ?: ""
            BookingType.HOTEL -> hotelDetails?.let {
                "${it.hotel.city} • ${it.nights} Night${if (it.nights > 1) "s" else ""}"
            } ?: ""
        }

    companion object {
        /// Helper conversion rate: 100 travel points = $1.00 discount
        fun discountValue(points: Int): Double = points / 100.0
    }
}
