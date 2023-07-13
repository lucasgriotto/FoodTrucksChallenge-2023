package com.griotto.foodtruck.domain.usecase

import com.griotto.foodtruck.domain.model.FoodTruck
import com.griotto.foodtruck.domain.repository.FoodTrucksRepository
import com.griotto.foodtruck.domain.util.Response
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import javax.inject.Inject

class FetchOpenFoodTrucksUseCase @Inject constructor(
    private val repository: FoodTrucksRepository
) {

    suspend fun execute(forceRefresh: Boolean): Response<List<FoodTruck>> {
        val timeZone = TimeZone.getTimeZone("America/Los_Angeles")
        val calendar = Calendar.getInstance()

        val currentTime = SimpleDateFormat("HH:mm", Locale.ENGLISH).also { df ->
            df.timeZone = timeZone
        }.format(calendar.time)

        val datOfWeekStr = SimpleDateFormat("EEEE", Locale.ENGLISH).also { df ->
            df.timeZone = timeZone
        }.format(calendar.time)

        val query =
            "start24 <= '$currentTime' and end24 > '$currentTime' and dayofweekstr='$datOfWeekStr'"
        return repository.fetchOpenFoodTrucks(forceRefresh, query)
    }

}