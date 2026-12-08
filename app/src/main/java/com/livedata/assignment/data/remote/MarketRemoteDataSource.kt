package com.livedata.assignment.data.remote

import javax.inject.Inject

interface MarketRemoteDataSource {
    suspend fun getCandles(): List<List<String>>
}

class BinanceMarketRemoteDataSource @Inject constructor(
    private val api: BinanceApi,
) : MarketRemoteDataSource {
    override suspend fun getCandles(): List<List<String>> = api.getCandles()
}
