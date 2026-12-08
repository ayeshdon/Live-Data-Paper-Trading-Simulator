package com.livedata.assignment.data.repository

import com.livedata.assignment.data.remote.LivePriceDataSource
import com.livedata.assignment.domain.repository.LivePriceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LivePriceRepositoryImpl @Inject constructor(
    private val livePriceDataSource: LivePriceDataSource,
) : LivePriceRepository {
    override fun observePrices(): Flow<Double> = livePriceDataSource.observePrices()
}
