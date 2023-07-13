package com.griotto.foodtruck.presentation.ui.foodtrucks

import androidx.lifecycle.ViewModel
import com.griotto.foodtruck.presentation.di.viewmodel.ViewModelKey
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
@Suppress("UNUSED")
internal abstract class FoodTrucksModule {

    @Binds
    @IntoMap
    @ViewModelKey(FoodTrucksViewModel::class)
    abstract fun foodTrucksViewModel(viewModel: FoodTrucksViewModel): ViewModel

}
