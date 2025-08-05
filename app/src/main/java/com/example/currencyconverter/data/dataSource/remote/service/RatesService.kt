package com.example.currencyconverter.data.dataSource.remote.service

import com.example.currencyconverter.data.dataSource.remote.dto.RateDto

interface RatesService {
    suspend fun getRates(
        baseCurrencyCode: String,
        amount: Double
    ): List<RateDto>
}