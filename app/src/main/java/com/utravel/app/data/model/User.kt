package com.utravel.app.data.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val travelPoints: Int = 0,
    val tripsMade: Int = 0
)
