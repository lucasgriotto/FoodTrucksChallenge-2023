package com.griotto.foodtruck.presentation.di

import android.app.Application
import com.griotto.foodtruck.FoodTrucksApp
import com.griotto.foodtruck.data.di.DataModule
import com.griotto.foodtruck.data.network.NetworkModule
import com.griotto.foodtruck.presentation.di.module.ActivityModule
import com.griotto.foodtruck.presentation.di.module.ApplicationModule
import com.griotto.foodtruck.presentation.di.module.ViewModelModule
import dagger.BindsInstance
import dagger.Component
import dagger.android.AndroidInjector
import dagger.android.DaggerApplication
import dagger.android.support.AndroidSupportInjectionModule
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        AndroidSupportInjectionModule::class,
        ApplicationModule::class,
        ActivityModule::class,
        ViewModelModule::class,
        NetworkModule::class,
        DataModule::class,
    ]
)
interface AppComponent : AndroidInjector<DaggerApplication> {

    fun inject(application: FoodTrucksApp)

    @Component.Builder
    interface Builder {

        fun build(): AppComponent

        @BindsInstance
        fun applicationBind(application: Application): Builder
    }

}
