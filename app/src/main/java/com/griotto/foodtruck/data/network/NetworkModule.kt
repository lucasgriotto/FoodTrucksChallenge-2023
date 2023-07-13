package com.griotto.foodtruck.data.network

import com.griotto.foodtruck.BuildConfig
import com.griotto.foodtruck.data.network.service.FoodTruckService
import dagger.Module
import dagger.Provides
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@Suppress("UNUSED")
class NetworkModule {

    @Provides
    @Singleton
    fun provideFoodTruckService(retrofit: Retrofit): FoodTruckService {
        return retrofit.create(FoodTruckService::class.java)
    }

    @Provides
    @Singleton
    fun providesRetrofitClient(
        loggingInterceptor: HttpLoggingInterceptor
    ): Retrofit {
        val httpClient = OkHttpClient.Builder()
        httpClient.addInterceptor(loggingInterceptor)
        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(httpClient.build())
            .build()
    }

    @Provides
    @Singleton
    fun providesHttpLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor()
            .setLevel(
                if (BuildConfig.DEBUG)
                    HttpLoggingInterceptor.Level.BODY
                else
                    HttpLoggingInterceptor.Level.NONE
            )
    }

}