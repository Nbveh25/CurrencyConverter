package com.example.currencyconverter.presentation.screen.currencyScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencyconverter.domain.usecase.GetAvailableCurrenciesUseCase
import com.example.currencyconverter.domain.usecase.GetRatesUseCase
import com.example.currencyconverter.presentation.item.CurrencyItem
import com.example.currencyconverter.presentation.item.toItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CurrencyViewModel @Inject constructor(
    private val getRatesUseCase: GetRatesUseCase,
    private val getAvailableCurrenciesUseCase: GetAvailableCurrenciesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<CurrencyScreenState>(CurrencyScreenState.Initial)
    val state: StateFlow<CurrencyScreenState> = _state.asStateFlow()

    init {
        getRateList("EUR", 1.0)
    }

    fun getRateList(
        currencyCode: String,
        amount: Double
    ) {
        _state.value = CurrencyScreenState.Loading
        viewModelScope.launch {
            getRatesUseCase.invoke(
                currencyCode = currencyCode,
                amount = amount
            ).onSuccess { data ->
                _state.value = CurrencyScreenState.Success(data = data)
            }.onFailure { error ->
                _state.value = CurrencyScreenState.Error(message = error.message ?: "Unknown error")
            }
        }
    }

    fun updateRateList(
        targetCurrencyCode: String,
        targetValue: Double
    ) {
        viewModelScope.launch {
            getAvailableCurrenciesUseCase.invoke(
                targetCurrencyCode, targetValue
            ).onSuccess { data ->
                _state.value = CurrencyScreenState.Success(data = data)
            }.onFailure { error ->
                _state.value = CurrencyScreenState.Error(message = error.message ?: "Unknown error")
            }
        }
    }

}