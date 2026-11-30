package com.lucasdev.proxi.di

import com.mapbox.search.autocomplete.PlaceAutocomplete
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object MapboxModule {
    @Provides
    fun provideAutoComplete() = PlaceAutocomplete.create(locationProvider = null)
}