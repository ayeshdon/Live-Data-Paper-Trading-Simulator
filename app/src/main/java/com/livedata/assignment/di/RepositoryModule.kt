package com.livedata.assignment.di

import com.livedata.assignment.data.remote.BinanceMarketRemoteDataSource
import com.livedata.assignment.data.remote.BinanceWebSocketDataSource
import com.livedata.assignment.data.remote.LivePriceDataSource
import com.livedata.assignment.data.remote.MarketRemoteDataSource
import com.livedata.assignment.data.repository.LivePriceRepositoryImpl
import com.livedata.assignment.data.repository.MarketRepositoryImpl
import com.livedata.assignment.data.repository.PaperTradingRepositoryImpl
import com.livedata.assignment.domain.repository.LivePriceRepository
import com.livedata.assignment.domain.repository.MarketRepository
import com.livedata.assignment.domain.repository.PaperTradingRepository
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
    abstract fun bindMarketRemoteDataSource(
        implementation: BinanceMarketRemoteDataSource,
    ): MarketRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindLivePriceDataSource(
        implementation: BinanceWebSocketDataSource,
    ): LivePriceDataSource

    @Binds
    @Singleton
    abstract fun bindMarketRepository(
        implementation: MarketRepositoryImpl,
    ): MarketRepository

    @Binds
    @Singleton
    abstract fun bindLivePriceRepository(
        implementation: LivePriceRepositoryImpl,
    ): LivePriceRepository

    @Binds
    @Singleton
    abstract fun bindPaperTradingRepository(
        implementation: PaperTradingRepositoryImpl,
    ): PaperTradingRepository
}
