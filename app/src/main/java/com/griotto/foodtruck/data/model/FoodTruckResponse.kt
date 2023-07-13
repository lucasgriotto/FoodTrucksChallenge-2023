package com.griotto.foodtruck.data.model

import com.griotto.foodtruck.domain.model.FoodTruck

data class FoodTruckResponse(
    val applicant: String,
    val dayofweekstr: String,
    val end24: String,
    val latitude: String,
    val location: String,
    val longitude: String,
    val optionaltext: String?,
    val start24: String,
    val starttime: String,
    val endtime: String
)

fun FoodTruckResponse.toFoodTruckModel(): FoodTruck {
    return FoodTruck(
        applicant,
        dayofweekstr,
        end24,
        latitude,
        location,
        longitude,
        optionaltext,
        start24,
        starttime,
        endtime
    )
}
