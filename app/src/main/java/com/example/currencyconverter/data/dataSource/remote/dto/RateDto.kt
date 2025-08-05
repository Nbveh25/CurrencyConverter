package com.example.currencyconverter.data.dataSource.remote.dto

data class RateDto(
    val currency: String,
    val value: Double
)

fun RateDto.toCurrencyDto(
    flagUrl: String,
    currencyName: String,
) = CurrencyDto(
    flagUrl = flagUrl,
    currencyCode = currency,
    currencyName = currencyName,
    value = value
)