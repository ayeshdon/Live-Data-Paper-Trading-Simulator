package com.livedata.assignment.data.remote

import kotlinx.coroutines.flow.Flow

interface LivePriceDataSource {
    fun observePrices(): Flow<Double>
}
