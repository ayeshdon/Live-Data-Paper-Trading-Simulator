package com.livedata.assignment.data.remote

interface MarketRemoteDataSource {
    suspend fun getCandles(): List<List<String>>
}

class BinanceMarketRemoteDataSource(
    private val api: BinanceApi,
) : MarketRemoteDataSource {
    override suspend fun getCandles(): List<List<String>> = api.getCandles()
}
