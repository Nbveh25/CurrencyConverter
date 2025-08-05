package com.example.currencyconverter.presentation.screen.exchangeScreen

sealed class ExchangeScreenState() {
    object Initial : ExchangeScreenState()
    object Loading : ExchangeScreenState()
    data class Error(val message: String): ExchangeScreenState()
    object Success: ExchangeScreenState()
}