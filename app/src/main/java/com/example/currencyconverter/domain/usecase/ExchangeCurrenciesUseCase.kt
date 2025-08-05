package com.example.currencyconverter.domain.usecase

import com.example.currencyconverter.domain.entity.CurrencyModel
import com.example.currencyconverter.domain.repository.AccountRepository
import jakarta.inject.Inject

class ExchangeCurrenciesUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {

    suspend operator fun invoke(
        firstCurrency: CurrencyModel,
        secondCurrency: CurrencyModel
    ): Result<Unit> = runCatching {
        if (!accountRepository.subAccount(secondCurrency)) {
            throw Exception("Not enough ${secondCurrency.currencyCode}")
        }
        accountRepository.addAccount(firstCurrency)
    }

}