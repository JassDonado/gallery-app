package co.edu.iub.galeriaapp.di

import co.edu.iub.galeriaapp.data.repository.GaleriaRepositoryImpl
import co.edu.iub.galeriaapp.domain.repository.GaleriaRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    @Binds
    abstract fun repositorio(impl: GaleriaRepositoryImpl): GaleriaRepository
}