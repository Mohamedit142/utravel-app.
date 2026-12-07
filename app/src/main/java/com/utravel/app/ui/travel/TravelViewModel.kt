package com.utravel.app.ui.travel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utravel.app.data.model.TravelQuestion
import com.utravel.app.data.repository.TravelRepository
import kotlinx.coroutines.flow.*

class TravelViewModel(private val repository: TravelRepository) : ViewModel() {
    private val _questions = repository.getTravelQuestions()
    val questions: StateFlow<List<TravelQuestion>> = _questions.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _walletPoints = MutableStateFlow(0)
    val walletPoints: StateFlow<Int> = _walletPoints.asStateFlow()

    private val _currentStreak = MutableStateFlow(0)
    val currentStreak: StateFlow<Int> = _currentStreak.asStateFlow()

    fun addPoints(points: Int) {
        _walletPoints.value += points
        _currentStreak.value += 1
    }

    fun resetStreak() {
        _currentStreak.value = 0
    }
}
