package com.livedata.assignment.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface BinanceApi {
    @GET("api/v3/klines")
    suspend fun getCandles(
        @Query("symbol") symbol: String = "BTCUSDT",
        @Query("interval") interval: String = "1h",
        @Query("limit") limit: Int = 24,
    ): List<List<String>>

}
