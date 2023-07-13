package com.griotto.foodtruck.presentation.ui.foodtrucks

import com.griotto.foodtruck.presentation.ui.foodtrucks.adapter.FoodTruckDisplayModel
import com.griotto.foodtruck.presentation.utils.errorfactory.AppError

sealed class FoodTruckScreenState {

    object Loading : FoodTruckScreenState()

    data class Success(val data: List<FoodTruckDisplayModel>) : FoodTruckScreenState()

    object NoOpenFoodTrucks : FoodTruckScreenState()

    data class Error(val error: AppError) : FoodTruckScreenState()

}
