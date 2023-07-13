package com.griotto.foodtruck.domain.repository

import com.griotto.foodtruck.domain.model.FoodTruck
import com.griotto.foodtruck.domain.util.Response

interface FoodTrucksRepository {

    suspend fun fetchOpenFoodTrucks(forceRefresh: Boolean, query: String): Response<List<FoodTruck>>

}