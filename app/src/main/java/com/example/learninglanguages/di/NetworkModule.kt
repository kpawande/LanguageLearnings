package com.example.learninglanguages.di

import androidx.compose.ui.util.trace
import com.example.learninglanguages.data.network.CommunityApi
import com.google.gson.Gson
import dagger.Lazy
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Call
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideGson(): Gson {
        return Gson()
    }

    @Singleton
    @Provides
    fun provideRetrofit(okHttpCallFactory: Lazy<Call.Factory>): Retrofit =
        Retrofit.Builder()
            .callFactory { okHttpCallFactory.get().newCall(it) }
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(CommunityApi.BASE_URL)
            .build()

    @Provides
    @Singleton
    fun okHttpCallFactory(): Call.Factory = trace("ComposeHttpClient") {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor()).build()
    }
}
