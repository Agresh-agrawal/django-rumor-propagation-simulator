package com.healthmate.app.data

import kotlinx.serialization.Serializable

@Serializable
data class MonthlyNutrition(
    val user_id: String,
    val email: String,
    val year: Int,
    val month: Int,
    val calories: Int,
    val protein: Int,
    val carbs: Int,
    val fats: Int
)
