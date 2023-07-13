package com.griotto.foodtruck.presentation.di.module

import com.griotto.foodtruck.presentation.di.scope.FragmentScoped
import com.griotto.foodtruck.presentation.ui.foodtrucks.FoodTrucksFragment
import com.griotto.foodtruck.presentation.ui.foodtrucks.FoodTrucksModule
import com.griotto.foodtruck.presentation.ui.foodtrucksmap.FoodTrucksMapsFragment
import com.griotto.foodtruck.presentation.ui.foodtrucksmap.FoodTrucksMapsModule
import dagger.Module
import dagger.android.ContributesAndroidInjector

@Module
@Suppress("UNUSED")
abstract class FragmentModule {

    @FragmentScoped
    @ContributesAndroidInjector(modules = [FoodTrucksModule::class])
    abstract fun foodTrucksFragment(): FoodTrucksFragment

    @FragmentScoped
    @ContributesAndroidInjector(modules = [FoodTrucksMapsModule::class])
    abstract fun foodTrucksMapsFragment(): FoodTrucksMapsFragment

}
