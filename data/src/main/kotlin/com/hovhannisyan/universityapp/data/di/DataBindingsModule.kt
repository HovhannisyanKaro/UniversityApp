package com.hovhannisyan.universityapp.data.di

import com.hovhannisyan.universityapp.data.local.UniversityStorage
import com.hovhannisyan.universityapp.data.local.UniversityStorageImpl
import com.hovhannisyan.universityapp.data.remote.UniversityNetworkAdapter
import com.hovhannisyan.universityapp.data.remote.UniversityNetworkPort
import com.hovhannisyan.universityapp.data.repository.UniversityRepositoryImpl
import com.hovhannisyan.universityapp.domain.repository.UniversityRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataBindingsModule {
    @Binds
    @Singleton
    abstract fun bindNetworkPort(impl: UniversityNetworkAdapter): UniversityNetworkPort

    @Binds
    @Singleton
    abstract fun bindStorage(impl: UniversityStorageImpl): UniversityStorage

    @Binds
    @Singleton
    abstract fun bindRepository(impl: UniversityRepositoryImpl): UniversityRepository
}
