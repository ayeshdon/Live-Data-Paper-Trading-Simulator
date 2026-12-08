package com.livedata.assignment.domain.usecase

import com.livedata.assignment.domain.model.MarketSnapshot
import com.livedata.assignment.domain.repository.MarketRepository

class GetMarketSnapshotUseCase(
    private val marketRepository: MarketRepository,
) {
    suspend operator fun invoke(): MarketSnapshot = marketRepository.getMarketSnapshot()
}
