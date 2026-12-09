package com.livedata.assignment.data.remote

import javax.inject.Inject

class BinanceMarketRemoteDataSource @Inject constructor(
    private val api: BinanceApi,
) : MarketRemoteDataSource {
    override suspend fun getCandles(): List<List<String>> = api.getCandles()
}
