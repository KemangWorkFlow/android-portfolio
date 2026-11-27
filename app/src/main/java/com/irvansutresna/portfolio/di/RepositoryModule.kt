package com.irvansutresna.portfolio.di

import com.irvansutresna.portfolio.data.DefaultPortfolioRepository
import com.irvansutresna.portfolio.data.PortfolioRepository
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
    abstract fun bindPortfolioRepository(
        impl: DefaultPortfolioRepository,
    ): PortfolioRepository
}
