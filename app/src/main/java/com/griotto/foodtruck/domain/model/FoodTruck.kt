package com.griotto.foodtruck.domain.model

data class FoodTruck(
    val applicant: String,
    val dayOfWeekStr: String,
    val end24: String,
    val latitude: String,
    val location: String,
    val longitude: String,
    val description: String?,
    val start24: String,
    val startTime: String,
    val endTime: String
)