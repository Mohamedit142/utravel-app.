package com.utravel.app.data.repository

import com.utravel.app.data.model.Flight
import com.utravel.app.data.model.Hotel
import com.utravel.app.data.model.TravelQuestion
import kotlinx.coroutines.flow.Flow

interface TravelRepository {
    fun getFlights(): Flow<List<Flight>>
    fun getHotels(): Flow<List<Hotel>>
    fun getTravelQuestions(): Flow<List<TravelQuestion>>
}
