package com.jithin.akcademoapplication.core.di

import com.jithin.akcademoapplication.feature.products.data.remote.datasource.ProductRemoteDataSource
import com.jithin.akcademoapplication.feature.products.data.remote.datasource.ProductRemoteDataSourceImpl
import com.jithin.akcademoapplication.feature.products.data.repository.ProductRepositoryImpl
import com.jithin.akcademoapplication.feature.products.domain.repository.ProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindProductRemoteDataSource(
        impl: ProductRemoteDataSourceImpl
    ): ProductRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        impl: ProductRepositoryImpl
    ): ProductRepository
}
