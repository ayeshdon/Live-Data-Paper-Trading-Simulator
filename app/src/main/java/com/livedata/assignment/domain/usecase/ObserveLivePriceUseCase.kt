package com.livedata.assignment.domain.usecase

import com.livedata.assignment.domain.repository.LivePriceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveLivePriceUseCase @Inject constructor(
    private val livePriceRepository: LivePriceRepository,
) {
    operator fun invoke(): Flow<Double> = livePriceRepository.observePrices()
}
