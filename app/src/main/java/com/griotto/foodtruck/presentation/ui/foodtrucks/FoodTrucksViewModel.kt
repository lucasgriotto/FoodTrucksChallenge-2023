package com.griotto.foodtruck.presentation.ui.foodtrucks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.griotto.foodtruck.domain.usecase.FetchOpenFoodTrucksUseCase
import com.griotto.foodtruck.domain.util.Response
import com.griotto.foodtruck.presentation.ui.foodtrucks.adapter.toFoodTruckDisplayModel
import com.griotto.foodtruck.presentation.utils.errorfactory.ErrorFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

class FoodTrucksViewModel @Inject constructor(
    private val fetchOpenFoodTrucksUseCase: FetchOpenFoodTrucksUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<FoodTruckScreenState>(FoodTruckScreenState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _event = MutableSharedFlow<FoodTruckScreenEvent>()
    val event = _event.asSharedFlow()

    fun fetchOpenFoodTrucks() {
        _uiState.value = FoodTruckScreenState.Loading
        viewModelScope.launch {
            when (val response = fetchOpenFoodTrucksUseCase.execute(true)) {
                is Response.Success -> {
                    if (response.data.isEmpty()) {
                        _uiState.value = FoodTruckScreenState.NoOpenFoodTrucks
                    } else {
                        withContext(Dispatchers.IO) {
                            val displayModels = response.data.map { it.toFoodTruckDisplayModel() }
                            _uiState.value = FoodTruckScreenState.Success(displayModels)
                        }
                    }
                }

                is Response.Error -> _uiState.value =
                    FoodTruckScreenState.Error(ErrorFactory.getError(response.error))
            }
        }
    }

    fun onMapMenuItemSelected() {
        _uiState.value.let { state ->
            if (state is FoodTruckScreenState.Success && state.data.isNotEmpty()) {
                viewModelScope.launch {
                    _event.emit(FoodTruckScreenEvent.NavigateToMaps)
                }
            }
        }
    }

}
