package com.example.currencyconverter.presentation.screen.currencyScreen

import com.example.currencyconverter.presentation.item.CurrencyItem

sealed class CurrencyScreenState() {
    object Initial: CurrencyScreenState()
    object Loading: CurrencyScreenState()
    data class Success(val data: List<CurrencyItem>): CurrencyScreenState()
    data class Error(val message: String): CurrencyScreenState()
}