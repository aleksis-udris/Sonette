package com.arcrevisor.sonette.modules

import com.arcrevisor.sonette.repositories.MusicRepo
import com.arcrevisor.sonette.repositories.MusicRepoImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindMusicRepo(impl: MusicRepoImpl): MusicRepo
}