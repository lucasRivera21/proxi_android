package com.lucasdev.proxi.main.di

import com.lucasdev.proxi.main.data.repository.MainRepository
import com.lucasdev.proxi.main.data.repository.MainRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class MainRepositoryModule {
    @Binds
    abstract fun bindMainRepository(impl: MainRepositoryImpl): MainRepository
}