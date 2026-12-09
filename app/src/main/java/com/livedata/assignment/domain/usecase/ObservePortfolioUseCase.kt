package com.livedata.assignment.domain.usecase

import com.livedata.assignment.domain.model.Portfolio
import com.livedata.assignment.domain.repository.PaperTradingRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObservePortfolioUseCase @Inject constructor(
    private val paperTradingRepository: PaperTradingRepository,
) {
    operator fun invoke(): Flow<Portfolio> = paperTradingRepository.observePortfolio()
}
