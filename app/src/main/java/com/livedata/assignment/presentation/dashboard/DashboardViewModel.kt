package com.livedata.assignment.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.livedata.assignment.domain.model.MarketSnapshot
import com.livedata.assignment.domain.usecase.GetMarketSnapshotUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface DashboardUiState {
    data object Loading : DashboardUiState
    data class Loaded(val market: MarketSnapshot) : DashboardUiState
    data class Error(val message: String) : DashboardUiState
}

class DashboardViewModel(
    private val getMarketSnapshot: GetMarketSnapshotUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadMarket()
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
}

class DashboardViewModelFactory(
    private val getMarketSnapshot: GetMarketSnapshotUseCase,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(DashboardViewModel::class.java))
        return DashboardViewModel(getMarketSnapshot) as T
    }
}
