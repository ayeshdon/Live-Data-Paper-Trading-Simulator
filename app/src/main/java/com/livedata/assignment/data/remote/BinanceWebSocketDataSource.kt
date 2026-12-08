package com.livedata.assignment.data.remote

import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import org.json.JSONException
import org.json.JSONObject
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

interface LivePriceDataSource {
    fun observePrices(): Flow<Double>
}

class BinanceWebSocketDataSource @Inject constructor(
    @param:Named("websocket") private val client: OkHttpClient,
) : LivePriceDataSource {
    override fun observePrices(): Flow<Double> = callbackFlow {
        val request = Request.Builder()
            .url(WEBSOCKET_URL)
            .build()

        Timber.tag(TAG).d("Connecting to Binance trade stream")
        val webSocket = client.newWebSocket(
            request,
            object : WebSocketListener() {
                override fun onOpen(webSocket: WebSocket, response: Response) {
                    Timber.tag(TAG).i("Connected to Binance BTCUSDT trade stream")
                }

                override fun onMessage(webSocket: WebSocket, text: String) {
                    try {
                        val price = JSONObject(text)
                            .getString(PRICE_FIELD)
                            .toDoubleOrNull()
                            ?.takeIf { it.isFinite() && it > 0.0 }

                        if (price == null) {
                            Timber.tag(TAG).w("Ignoring invalid trade price message")
                        } else {
                            trySend(price)
                        }
                    } catch (error: JSONException) {
                        Timber.tag(TAG).w(error, "Ignoring malformed Binance trade message")
                    }
                }

                override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                    Timber.tag(TAG).w("Binance WebSocket closed (code=%d)", code)
                    close(IllegalStateException("Binance WebSocket closed: $reason"))
                }

                override fun onFailure(
                    webSocket: WebSocket,
                    t: Throwable,
                    response: Response?,
                ) {
                    Timber.tag(TAG).e(t, "Binance WebSocket connection failed")
                    close(t)
                }
            },
        )

        awaitClose {
            Timber.tag(TAG).d("Disconnecting from Binance trade stream")
            webSocket.cancel()
        }
    }

    private companion object {
        const val TAG = "BinanceWebSocket"
        const val WEBSOCKET_URL = "wss://stream.binance.com:9443/ws/btcusdt@trade"
        const val PRICE_FIELD = "p"

    }
}
