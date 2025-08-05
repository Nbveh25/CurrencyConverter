package com.example.currencyconverter.domain.usecase

import com.example.currencyconverter.domain.entity.CurrencyModel
import com.example.currencyconverter.domain.repository.AccountRepository
import com.example.currencyconverter.presentation.item.toItem
import jakarta.inject.Inject

class GetAvailableCurrenciesUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {
    suspend operator fun invoke(
        targetCurrencyCode: String,
        targetAmount: Double
    ) = runCatching {
        accountRepository.getAvailableCurrencies(
            targetCurrencyCode = targetCurrencyCode,
            targetAmount = targetAmount
        ).map {
            it.toItem()
        }
    }
}