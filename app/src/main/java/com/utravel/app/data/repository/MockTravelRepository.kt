package com.utravel.app.data.repository

import com.utravel.app.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalDateTime

class MockTravelRepository : TravelRepository {
    override fun getFlights(): Flow<List<Flight>> = flowOf(
        listOf(
            Flight(
                airline = "U-Air",
                flightNumber = "UA123",
                origin = Airport("DXB", "Dubai", "Dubai International", "UAE"),
                destination = Airport("LHR", "London", "Heathrow", "UK"),
                departureTime = LocalDateTime.now().plusDays(1),
                arrivalTime = LocalDateTime.now().plusDays(1).plusHours(7),
                basePrice = 450.0,
                stops = 0
            ),
            Flight(
                airline = "SkyHigh",
                flightNumber = "SH987",
                origin = Airport("JFK", "New York", "John F. Kennedy", "USA"),
                destination = Airport("HND", "Tokyo", "Haneda", "Japan"),
                departureTime = LocalDateTime.now().plusDays(2),
                arrivalTime = LocalDateTime.now().plusDays(3).plusHours(14),
                basePrice = 1200.0,
                stops = 1
            ),
            Flight(
                airline = "U-Air",
                flightNumber = "UA456",
                origin = Airport("LHR", "London", "Heathrow", "UK"),
                destination = Airport("DXB", "Dubai", "Dubai International", "UAE"),
                departureTime = LocalDateTime.now().plusDays(3),
                arrivalTime = LocalDateTime.now().plusDays(3).plusHours(7),
                basePrice = 480.0,
                stops = 0
            ),
            Flight(
                airline = "EuroFly",
                flightNumber = "EF101",
                origin = Airport("CDG", "Paris", "Charles de Gaulle", "France"),
                destination = Airport("JFK", "New York", "John F. Kennedy", "USA"),
                departureTime = LocalDateTime.now().plusDays(1),
                arrivalTime = LocalDateTime.now().plusDays(1).plusHours(8),
                basePrice = 550.0,
                stops = 0
            )
        )
    )

    override fun getHotels(): Flow<List<Hotel>> = flowOf(
        listOf(
            Hotel(
                name = "Grand U-Resort",
                city = "Dubai",
                country = "UAE",
                address = "Palm Jumeirah",
                starRating = 5,
                guestScore = 9.5,
                reviewCount = 1200,
                imageUrl = "https://example.com/hotel1.jpg",
                description = "Luxury stay with ocean view.",
                amenities = listOf(HotelAmenity.WIFI, HotelAmenity.POOL, HotelAmenity.SPA),
                roomTypes = listOf(
                    RoomType(name = "Deluxe King", maxGuests = 2, pricePerNight = 350.0, bedDescription = "1 King Bed"),
                    RoomType(name = "Family Suite", maxGuests = 4, pricePerNight = 600.0, bedDescription = "2 Queen Beds")
                )
            )
        )
    )

    override fun getTravelQuestions(): Flow<List<TravelQuestion>> = flowOf(
        listOf(
            TravelQuestion(
                category = TravelCategory.LANDMARKS,
                difficulty = TravelDifficulty.EASY,
                questionText = "Where is the Eiffel Tower located?",
                options = listOf("London", "Paris", "Berlin", "Rome"),
                correctOptionIndex = 1,
                funFact = "The Eiffel Tower was originally intended for Barcelona."
            ),
            TravelQuestion(
                category = TravelCategory.AIRPORT_CODES,
                difficulty = TravelDifficulty.MEDIUM,
                questionText = "What is the airport code for Dubai International?",
                options = listOf("DUB", "DXB", "DOH", "AUH"),
                correctOptionIndex = 1,
                funFact = "DXB is the world's busiest airport by international passenger traffic."
            )
        )
    )
}
