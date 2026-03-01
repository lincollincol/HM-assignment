package com.lincollincol.hmassignment.data.di

import com.lincollincol.hmassignment.data.ProductsRepositoryImpl
import com.lincollincol.hmassignment.domain.products.repository.ProductsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal interface RepositoryModule {

    @Binds
    fun bindProductsRepository(impl: ProductsRepositoryImpl): ProductsRepository

}