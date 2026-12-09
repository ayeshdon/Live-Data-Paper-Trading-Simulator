package com.livedata.assignment.presentation.dashboard

import android.database.sqlite.SQLiteException
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.livedata.assignment.R
import com.livedata.assignment.domain.model.Portfolio
import com.livedata.assignment.domain.model.TradeSide
import com.livedata.assignment.domain.usecase.GetMarketSnapshotUseCase
import com.livedata.assignment.domain.usecase.ObserveLivePriceUseCase
import com.livedata.assignment.domain.usecase.ObservePortfolioUseCase
import com.livedata.assignment.domain.usecase.PlacePaperTradeUseCase
import com.livedata.assignment.presentation.dashboard.state.DashboardError
import com.livedata.assignment.presentation.dashboard.state.DashboardLoaded
import com.livedata.assignment.presentation.dashboard.state.DashboardLoading
import com.livedata.assignment.presentation.dashboard.state.DashboardUiState
import com.livedata.assignment.presentation.dashboard.state.PriceConnectionState
import com.livedata.assignment.presentation.model.StringResource
import com.livedata.assignment.presentation.model.UiText
import com.livedata.assignment.presentation.util.TradeErrorMapper
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import java.math.BigDecimal
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import timber.log.Timber


@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getMarketSnapshot: GetMarketSnapshotUseCase,
    private val observeLivePrice: ObserveLivePriceUseCase,
    private val observePortfolioUseCase: ObservePortfolioUseCase,
    private val placePaperTrade: PlacePaperTradeUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardLoading)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()
    private var latestLivePrice: Double? = null
    private var latestPortfolio: Portfolio? = null

    init {
        loadMarket()
        observePrices()
        observePortfolio()
    }

    fun loadMarket() {
        viewModelScope.launch {
            _uiState.value = DashboardLoading
            try {
                val market = getMarketSnapshot()
                _uiState.update { previous ->
                    DashboardLoaded(
                        market = market,
                        livePrice = latestLivePrice,
                        connectionState = if (latestLivePrice != null) {
                            PriceConnectionState.LIVE
                        } else {
                            (previous as? DashboardLoaded)
                                ?.connectionState ?: PriceConnectionState.CONNECTING
                        },
                        portfolio = latestPortfolio ?: Portfolio.initial(),
                    )
                }
            } catch (cancellation: CancellationException) {
                throw cancellation
            } catch (error: IOException) {
                _uiState.value = DashboardError(
                    StringResource(R.string.market_connection_error),
                )
            } catch (error: HttpException) {
                _uiState.value = DashboardError(
                    StringResource(R.string.market_http_error, error.code()),
                )
            } catch (error: IllegalArgumentException) {
                _uiState.value = DashboardError(
                    StringResource(R.string.invalid_market_data),
                )
            } catch (error: IllegalStateException) {
                _uiState.value = DashboardError(
                    StringResource(R.string.market_unavailable),
                )
            }
        }
    }

    private fun observePrices() {
        viewModelScope.launch {
            observeLivePrice().collect { price ->
                latestLivePrice = price
                _uiState.update { state ->
                    (state as? DashboardLoaded)
                        ?.copy(
                            livePrice = price,
                            connectionState = PriceConnectionState.LIVE,
                        )
                        ?: state
                }
            }
        }
    }

    private fun observePortfolio() {
        viewModelScope.launch {
            observePortfolioUseCase().collect { portfolio ->
                latestPortfolio = portfolio
                _uiState.update { state ->
                    (state as? DashboardLoaded)
                        ?.copy(portfolio = portfolio)
                        ?: state
                }
            }
        }
    }

    fun buyUsd(amount: String) {
        placeTrade(TradeSide.BUY, amount)
    }

    fun sellBtc(amount: String) {
        placeTrade(TradeSide.SELL, amount)
    }

    private fun placeTrade(side: TradeSide, input: String) {
        val price = latestLivePrice?.let(BigDecimal::valueOf)
        if (price == null) {
            setTradeMessage(StringResource(R.string.wait_for_live_price))
            return
        }

        val amount = input.trim().toBigDecimalOrNull()
        if (amount == null) {
            setTradeMessage(StringResource(R.string.invalid_order_amount))
            return
        }

        viewModelScope.launch {
            try {
                placePaperTrade(side, amount, price)
                setTradeMessage(
                    StringResource(
                            if (side == TradeSide.BUY) {
                                R.string.buy_completed
                            } else {
                                R.string.sell_completed
                            },
                    ),
                )
            } catch (error: IllegalArgumentException) {
                setTradeMessage(
                    TradeErrorMapper.map(error) ?: StringResource(R.string.order_failed),
                )
            } catch (error: IllegalStateException) {
                setTradeMessage(
                    TradeErrorMapper.map(error) ?: StringResource(R.string.order_failed),
                )
            } catch (error: SQLiteException) {
                Timber.e(error, "Unable to save paper-trading order")
                setTradeMessage(StringResource(R.string.order_save_failed))
            }
        }
    }

    private fun setTradeMessage(message: UiText) {
        _uiState.update { state ->
            (state as? DashboardLoaded)?.copy(tradeMessage = message) ?: state
        }
    }
}
