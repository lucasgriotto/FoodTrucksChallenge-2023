package com.griotto.foodtruck.data.repository

import androidx.annotation.WorkerThread
import com.griotto.foodtruck.data.model.toFoodTruckModel
import com.griotto.foodtruck.data.network.service.FoodTruckService
import com.griotto.foodtruck.domain.model.FoodTruck
import com.griotto.foodtruck.domain.repository.FoodTrucksRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class FoodTruckRepositoryImpl @Inject constructor(
    private val foodTruckService: FoodTruckService
) : FoodTrucksRepository {

    private var foodTrucksCache = emptyList<FoodTruck>()

    @WorkerThread
    override suspend fun fetchOpenFoodTrucks(forceRefresh: Boolean, query: String) =
        safeRepositoryCall {
            if (forceRefresh) {
                val foodTrucks = foodTruckService.fetchOpenFoodTrucks(query)
                withContext(Dispatchers.IO) {
                    foodTrucks
                        .sortedBy { it.applicant }
                        .map { it.toFoodTruckModel() }
                        .also { foodTrucks ->
                            foodTrucksCache = foodTrucks
                        }
                }
            } else {
                foodTrucksCache
            }
        }

}
