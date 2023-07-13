package com.griotto.foodtruck.presentation.ui.foodtrucksmap

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLng
import com.griotto.foodtruck.domain.model.FoodTruck
import com.griotto.foodtruck.domain.usecase.FetchOpenFoodTrucksUseCase
import com.griotto.foodtruck.domain.util.Response
import com.griotto.foodtruck.presentation.ui.foodtrucks.adapter.FoodTruckDisplayModel
import com.griotto.foodtruck.presentation.ui.foodtrucks.adapter.toFoodTruckDisplayModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

class FoodTrucksMapsViewModel @Inject constructor(
    private val fetchOpenFoodTrucksUseCase: FetchOpenFoodTrucksUseCase
) : ViewModel() {

    private val _event = MutableSharedFlow<FoodTrucksMapScreenEvent>()
    val event = _event.asSharedFlow()

    private var foodTrucks = listOf<FoodTruckDisplayModel>()
    private var isFirstMapLoad = true

    fun fetchOpenFoodTrucks() {
        viewModelScope.launch {
            when (val response = fetchOpenFoodTrucksUseCase.execute(false)) {
                is Response.Success -> {
                    withContext(Dispatchers.IO) {
                        val locations = getLocations(response.data)
                        foodTrucks = response.data.map { it.toFoodTruckDisplayModel() }
                        if (locations.isNotEmpty()) {
                            _event.emit(
                                FoodTrucksMapScreenEvent.DisplayFoodTruckMarkers(
                                    locations,
                                    isFirstMapLoad
                                )
                            )
                        }
                    }
                }

                else -> Unit
            }
        }
    }

    private fun getLocations(foodTrucks: List<FoodTruck>): List<LatLng> {
        return try {
            foodTrucks.map { foodTruck ->
                LatLng(foodTruck.latitude.toDouble(), foodTruck.longitude.toDouble())
            }
        } catch (e: NumberFormatException) {
            emptyList()
        }
    }

    fun onMarkerClick(index: Int) {
        foodTrucks.getOrNull(index)?.let { foodTruck ->
            viewModelScope.launch {
                _event.emit(FoodTrucksMapScreenEvent.DisplayFoodTruckDetail(foodTruck))
            }
        }
    }

    fun onMapLoaded() {
        this.isFirstMapLoad = false
    }

}

