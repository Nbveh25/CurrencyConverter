package com.example.currencyconverter.data.dataSource.remote.dto

import com.example.currencyconverter.domain.entity.CurrencyModel

data class CurrencyDto(
    val flagUrl: String,
    val currencyCode: String,
    val currencyName: String,
    val value: Double,
)

fun CurrencyDto.toModel() = CurrencyModel(
    flagUrl = flagUrl,
    currencyCode = currencyCode,
    currencyName = currencyName,
    value = value
)