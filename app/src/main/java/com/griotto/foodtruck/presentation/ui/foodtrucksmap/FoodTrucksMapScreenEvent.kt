package com.griotto.foodtruck.presentation.ui.foodtrucksmap

import com.google.android.gms.maps.model.LatLng
import com.griotto.foodtruck.presentation.ui.foodtrucks.adapter.FoodTruckDisplayModel

sealed class FoodTrucksMapScreenEvent {

    data class DisplayFoodTruckDetail(val data: FoodTruckDisplayModel) :
        FoodTrucksMapScreenEvent()

    data class DisplayFoodTruckMarkers(val data: List<LatLng>, val isFirstMapLoad: Boolean) :
        FoodTrucksMapScreenEvent()

}
