package com.livedata.assignment.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.livedata.assignment.domain.usecase.GetMarketSnapshotUseCase
import com.livedata.assignment.domain.usecase.ObserveLivePriceUseCase
import com.livedata.assignment.presentation.dashboard.state.DashboardUiState
import com.livedata.assignment.presentation.dashboard.state.PriceConnectionState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getMarketSnapshot: GetMarketSnapshotUseCase,
    private val observeLivePrice: ObserveLivePriceUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadMarket()
        observePrices()
    }

    fun loadMarket() {
        viewModelScope.launch {
            _uiState.value = DashboardUiState.Loading
            try {
                _uiState.value = DashboardUiState.Loaded(getMarketSnapshot())
            } catch (cancellation: CancellationException) {
                throw cancellation
            } catch (error: IOException) {
                _uiState.value = DashboardUiState.Error(
                    "Couldn't connect to Binance. Check your internet connection and try again.",
                )
            } catch (error: HttpException) {
                _uiState.value = DashboardUiState.Error(
                    "Market data is temporarily unavailable (HTTP ${error.code()}). Try again.",
                )
            } catch (error: IllegalArgumentException) {
                _uiState.value = DashboardUiState.Error(
                    "Binance returned invalid market data. Please try again.",
                )
            } catch (error: IllegalStateException) {
                _uiState.value = DashboardUiState.Error(
                    "Market data is temporarily unavailable. Please try again.",
                )
            }
        }
    }

    private fun observePrices() {
        viewModelScope.launch {
            observeLivePrice().collect { price ->
                _uiState.update { state ->
                    (state as? DashboardUiState.Loaded)
                        ?.copy(
                            livePrice = price,
                            connectionState = PriceConnectionState.LIVE,
                        )
                        ?: state
                }
            }
        }
    }
}
