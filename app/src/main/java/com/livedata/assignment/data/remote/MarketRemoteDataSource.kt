package com.livedata.assignment.data.remote

interface MarketRemoteDataSource {
    suspend fun getCandles(): List<List<String>>
}
