package com.example.currencyconverter.data.dataSource.repository

import com.example.currencyconverter.data.dataSource.remote.dto.RateDto
import com.example.currencyconverter.data.dataSource.remote.dto.toCurrencyDto
import com.example.currencyconverter.data.dataSource.remote.dto.toModel
import com.example.currencyconverter.data.dataSource.remote.service.RatesService
import com.example.currencyconverter.data.util.CurrencyResource
import com.example.currencyconverter.domain.entity.CurrencyModel
import com.example.currencyconverter.domain.repository.RateRepository
import jakarta.inject.Inject

class RateRepositoryImpl @Inject constructor(
    private val ratesService: RatesService
) : RateRepository {

    override suspend fun getRates(
        currencyCode: String,
        amount: Double
    ): List<CurrencyModel> {

        var rates: List<RateDto> = ratesService.getRates(currencyCode, amount)

        return rates.map {
            var currencyInfo = CurrencyResource.getCurrencyInfo(it.currency)
            it.toCurrencyDto(
                flagUrl = currencyInfo?.third ?: "Unknown flag",
                currencyName = currencyInfo?.second ?: "Unknown name",
            ).toModel()
        }

    }
}