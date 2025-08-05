package com.example.currencyconverter.presentation.screen.exchangeScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencyconverter.domain.entity.Currency
import com.example.currencyconverter.domain.usecase.ExchangeCurrenciesUseCase
import com.example.currencyconverter.domain.usecase.SaveTransactionUseCase
import com.example.currencyconverter.presentation.item.CurrencyItem
import com.example.currencyconverter.presentation.item.toModel
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ExchangeViewModel @Inject constructor(
    private val saveTransactionUseCase: SaveTransactionUseCase,
    private val exchangeCurrenciesUseCase: ExchangeCurrenciesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<ExchangeScreenState>(ExchangeScreenState.Initial)
    val state: StateFlow<ExchangeScreenState> = _state.asStateFlow()

    fun exchangeCurrencies(firstCurrency: CurrencyItem?, secondCurrency: CurrencyItem?) {

        viewModelScope.launch {
            firstCurrency?.currencyCode?.let { from ->
                secondCurrency?.currencyCode?.let { to ->
                    firstCurrency.value.let { fromAmount ->
                        secondCurrency.value.let { toAmount ->
                            saveTransactionUseCase.invoke(
                                from = from ,
                                to = to ,
                                fromAmount = fromAmount ,
                                toAmount = toAmount
                            )
                        }
                    }
                }
            }

            firstCurrency?.let {
                secondCurrency?.let { it1 ->
                    exchangeCurrenciesUseCase.invoke(
                        it.toModel(),
                        it1.toModel()
                    ).onSuccess {
                        //println("Transaction successful!")
                        _state.value = ExchangeScreenState.Success
                    }.onFailure {
                        _state.value = ExchangeScreenState.Error("Not enough ${secondCurrency.currencyCode}")
                    }
                }
            }


        }

    }

}