package com.lincollincol.hmassignment.domain.products.di

import com.lincollincol.hmassignment.domain.products.GetProductsUseCase
import com.lincollincol.hmassignment.domain.products.GetProductsUseCaseImpl
import com.lincollincol.hmassignment.domain.products.SaveProductUseCase
import com.lincollincol.hmassignment.domain.products.SaveProductUseCaseImpl
import com.lincollincol.hmassignment.domain.products.repository.ProductsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal interface UseCaseModule {

    @Binds
    fun bindGetProductsUseCase(impl: GetProductsUseCaseImpl): GetProductsUseCase

    @Binds
    fun bindSaveProductUseCase(impl: SaveProductUseCaseImpl): SaveProductUseCase

}