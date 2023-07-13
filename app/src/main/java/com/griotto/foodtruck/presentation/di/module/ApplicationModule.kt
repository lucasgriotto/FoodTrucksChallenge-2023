package com.griotto.foodtruck.presentation.di.module

import android.app.Application
import android.content.Context
import dagger.Binds
import dagger.Module

@Module
@Suppress("UNUSED")
abstract class ApplicationModule {

    @Binds
    abstract fun bindContext(application: Application): Context

}
