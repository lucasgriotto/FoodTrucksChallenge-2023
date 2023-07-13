package com.griotto.foodtruck.presentation.ui.foodtrucksmap

import androidx.lifecycle.ViewModel
import com.griotto.foodtruck.presentation.di.viewmodel.ViewModelKey
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
@Suppress("UNUSED")
internal abstract class FoodTrucksMapsModule {

    @Binds
    @IntoMap
    @ViewModelKey(FoodTrucksMapsViewModel::class)
    abstract fun foodTrucksMapsViewModel(viewModel: FoodTrucksMapsViewModel): ViewModel

}
