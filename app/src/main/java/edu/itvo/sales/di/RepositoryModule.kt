package edu.itvo.sales.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.itvo.sales.data.repository.CustomerRepositoryImpl
import edu.itvo.sales.data.repository.ProductRepositoryImpl
import edu.itvo.sales.domain.repository.CustomerRepository
import edu.itvo.sales.domain.repository.ProductRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        repository: ProductRepositoryImpl
    ): ProductRepository

    @Binds
    @Singleton
    abstract fun bindCustomerRepository(
        repository: CustomerRepositoryImpl
    ): CustomerRepository
}