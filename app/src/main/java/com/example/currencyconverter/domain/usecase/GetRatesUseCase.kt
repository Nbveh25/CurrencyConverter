package com.example.currencyconverter.domain.usecase

import com.example.currencyconverter.domain.repository.RateRepository
import com.example.currencyconverter.presentation.item.toItem
import jakarta.inject.Inject

class GetRatesUseCase @Inject constructor(
    private val rateRepository: RateRepository
) {
    suspend operator fun invoke(
        currencyCode: String,
        amount: Double
    ) = runCatching {
        rateRepository.getRates(
            currencyCode,
            amount
        ).map { it.toItem() }
    }
}