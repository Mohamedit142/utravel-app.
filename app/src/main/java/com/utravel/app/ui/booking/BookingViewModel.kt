package com.utravel.app.ui.booking

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utravel.app.data.model.*
import com.utravel.app.data.repository.TravelRepository
import kotlinx.coroutines.flow.*

class BookingViewModel(private val repository: TravelRepository) : ViewModel() {
    private val _allFlights = repository.getFlights()
    private val _originFilter = MutableStateFlow("")
    private val _destinationFilter = MutableStateFlow("")

    val flights: StateFlow<List<Flight>> = combine(_allFlights, _originFilter, _destinationFilter) { flights, origin, dest ->
        flights.filter { 
            (origin.isBlank() || it.origin.city.contains(origin, ignoreCase = true) || it.origin.id.contains(origin, ignoreCase = true)) &&
            (dest.isBlank() || it.destination.city.contains(dest, ignoreCase = true) || it.destination.id.contains(dest, ignoreCase = true))
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun updateOriginFilter(query: String) { _originFilter.value = query }
    fun updateDestinationFilter(query: String) { _destinationFilter.value = query }

    private val _hotels = repository.getHotels()
    val hotels: StateFlow<List<Hotel>> = _hotels.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Checkout Logic
    private val _travelPointsToRedeem = MutableStateFlow(0)
    val travelPointsToRedeem: StateFlow<Int> = _travelPointsToRedeem.asStateFlow()

    fun setRedeemedPoints(points: Int) {
        _travelPointsToRedeem.value = points
    }

    fun calculateFinalPrice(subtotal: Double): Double {
        val discount = Booking.discountValue(_travelPointsToRedeem.value)
        return kotlin.math.max(0.0, subtotal - discount)
    }
}
