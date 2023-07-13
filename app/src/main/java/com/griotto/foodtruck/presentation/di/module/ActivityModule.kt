package com.griotto.foodtruck.presentation.di.module

import com.griotto.foodtruck.presentation.ui.navigation.NavigationActivity
import dagger.Module
import dagger.android.ContributesAndroidInjector

@Module
@Suppress("UNUSED")
abstract class ActivityModule {

    @ContributesAndroidInjector(modules = [FragmentModule::class])
    abstract fun navigationActivity(): NavigationActivity

}