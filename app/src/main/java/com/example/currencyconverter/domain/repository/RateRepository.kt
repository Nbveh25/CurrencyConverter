package com.example.currencyconverter.domain.repository

import com.example.currencyconverter.domain.entity.CurrencyModel

interface RateRepository {
    suspend fun getRates(
        currencyCode: String,
        amount: Double
    ): List<CurrencyModel>
}