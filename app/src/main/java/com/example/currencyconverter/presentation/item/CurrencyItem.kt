package com.example.currencyconverter.presentation.item

import com.example.currencyconverter.domain.entity.CurrencyModel
import java.io.Serializable

class CurrencyItem(
    val flagUrl: String,
    val currencyCode: String,
    val currencyName: String,
    val value: Double
): Serializable

fun CurrencyItem.toModel() = CurrencyModel(
    flagUrl = flagUrl,
    currencyCode = currencyCode,
    currencyName = currencyName,
    value = value
)

fun CurrencyModel.toItem() = CurrencyItem(
    flagUrl = flagUrl,
    currencyCode = currencyCode,
    currencyName = currencyName,
    value = value
)
