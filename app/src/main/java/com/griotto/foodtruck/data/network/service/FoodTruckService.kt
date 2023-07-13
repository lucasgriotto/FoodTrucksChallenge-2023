package com.griotto.foodtruck.data.network.service

import com.griotto.foodtruck.data.model.FoodTruckResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface FoodTruckService {

    @GET("jjew-r69b.json")
    suspend fun fetchOpenFoodTrucks(@Query("\$where") query: String): List<FoodTruckResponse>

}