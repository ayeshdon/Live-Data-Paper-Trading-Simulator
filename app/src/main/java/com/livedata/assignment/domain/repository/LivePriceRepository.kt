package com.livedata.assignment.domain.repository

import kotlinx.coroutines.flow.Flow

interface LivePriceRepository {
    fun observePrices(): Flow<Double>
}
