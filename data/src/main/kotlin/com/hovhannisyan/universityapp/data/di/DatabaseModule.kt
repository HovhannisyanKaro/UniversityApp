package com.hovhannisyan.universityapp.data.di

import android.content.Context
import androidx.room.Room
import com.hovhannisyan.universityapp.data.local.UniversityDao
import com.hovhannisyan.universityapp.data.local.UniversityDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): UniversityDatabase =
        Room.databaseBuilder(context, UniversityDatabase::class.java, UniversityDatabase.NAME)
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideUniversityDao(database: UniversityDatabase): UniversityDao =
        database.universityDao()
}
