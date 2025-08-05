package com.example.currencyconverter.presentation.screen.transationScreen

import com.example.currencyconverter.presentation.item.TransactionItem

sealed class TransactionScreenState {
    object Initial : TransactionScreenState()
    object Loading : TransactionScreenState()
    data class Error(val message: String) : TransactionScreenState()
    data class Success(val data: List<TransactionItem>) : TransactionScreenState()

}