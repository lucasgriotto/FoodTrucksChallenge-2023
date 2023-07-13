package com.griotto.foodtruck.presentation.ui.foodtrucks.adapter

import com.griotto.foodtruck.domain.model.FoodTruck

data class FoodTruckDisplayModel(
    val applicant: String,
    val location: String,
    val description: String?,
    val time: String
)

fun FoodTruck.toFoodTruckDisplayModel(): FoodTruckDisplayModel {
    return FoodTruckDisplayModel(
        applicant, location, description, "$startTime - $endTime"
    )
}
