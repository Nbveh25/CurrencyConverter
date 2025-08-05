package com.example.currencyconverter.domain.repository

import com.example.currencyconverter.domain.entity.CurrencyModel

interface AccountRepository {

    suspend fun getAvailableCurrencies(
        targetCurrencyCode: String,
        targetAmount: Double
    ): List<CurrencyModel>

    // adding account by currencyCode
    suspend fun addAccount(currency: CurrencyModel)

    // subtracting account by currencyCode
    suspend fun subAccount(currency: CurrencyModel): Boolean
}