package com.griotto.foodtruck.data.di

import com.griotto.foodtruck.data.repository.FoodTruckRepositoryImpl
import com.griotto.foodtruck.domain.repository.FoodTrucksRepository
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
@Suppress("UNUSED")
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindFoodTrucksRepository(repository: FoodTruckRepositoryImpl): FoodTrucksRepository

}
