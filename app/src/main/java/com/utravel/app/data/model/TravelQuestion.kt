package com.utravel.app.data.model

import java.util.UUID

enum class TravelCategory(val displayName: String) {
    LANDMARKS("World Landmarks"),
    GEOGRAPHY("Geography"),
    AIRPORT_CODES("Airport Codes"),
    LOCAL_CULTURE("Local Culture")
}

enum class TravelDifficulty(val displayName: String, val pointReward: Int) {
    EASY("Easy", 50),
    MEDIUM("Medium", 100),
    HARD("Hard", 200)
}

data class TravelQuestion(
    val id: String = UUID.randomUUID().toString(),
    val category: TravelCategory,
    val difficulty: TravelDifficulty,
    val questionText: String,
    val options: List<String>,         // Always 4 choices
    val correctOptionIndex: Int,       // 0..3
    val funFact: String                // Shown after user answers
) {
    fun isCorrect(selectedIndex: Int): Boolean {
        return selectedIndex == correctOptionIndex
    }
}
