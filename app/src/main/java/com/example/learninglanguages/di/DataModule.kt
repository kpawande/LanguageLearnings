package com.example.learninglanguages.di

import com.example.learninglanguages.data.network.CommunityApi
import com.example.learninglanguages.data.network.CommunityDataSource
import com.example.learninglanguages.data.network.CommunityDataSourceImpl
import com.example.learninglanguages.data.repository.CommunityRepositoryImpl
import com.example.learninglanguages.data.repository.CommunityRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {
    @Binds
    @Singleton
    fun bindCommunityRepository(
        impl: CommunityRepositoryImpl
    ): CommunityRepository

    @Binds
    fun bindCommunityDataSource(
        impl: CommunityDataSourceImpl
    ): CommunityDataSource

    companion object {
        @Provides
        @Singleton
        fun provideNewaApiInterface(
            retrofit: Retrofit,
        ): CommunityApi {
            return retrofit.create(CommunityApi::class.java)
        }
    }
}