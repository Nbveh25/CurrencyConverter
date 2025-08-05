package com.example.currencyconverter.domain.entity

import androidx.compose.runtime.Immutable

@Immutable
class CurrencyModel(
    val flagUrl: String,
    val currencyCode: String,
    val currencyName: String,
    val balance: Double,
    val value: Double
)

