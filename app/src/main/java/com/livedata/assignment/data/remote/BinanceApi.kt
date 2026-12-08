package com.livedata.assignment.data.remote

import com.livedata.assignment.BuildConfig
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import timber.log.Timber

interface BinanceApi {
    @GET("api/v3/klines")
    suspend fun getCandles(
        @Query("symbol") symbol: String = "BTCUSDT",
        @Query("interval") interval: String = "1h",
        @Query("limit") limit: Int = 24,
    ): List<List<String>>

    companion object {
        fun create(): BinanceApi {
            val okHttpClient = OkHttpClient.Builder().apply {
                if (BuildConfig.DEBUG) {
                    val loggingInterceptor = HttpLoggingInterceptor { message ->
                        Timber.tag(HTTP_LOG_TAG).d(message)
                    }.apply {
                        level = HttpLoggingInterceptor.Level.BODY
                    }
                    addInterceptor(loggingInterceptor)
                }
            }.build()

            return Retrofit.Builder()
                .baseUrl("https://api.binance.com/")
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(BinanceApi::class.java)
        }

        private const val HTTP_LOG_TAG = "BinanceHttp"
    }
}
