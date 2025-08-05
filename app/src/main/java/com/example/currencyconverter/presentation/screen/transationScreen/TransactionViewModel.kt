package com.example.currencyconverter.presentation.screen.transationScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencyconverter.domain.usecase.GetTransactionsUseCase
import com.example.currencyconverter.presentation.item.toItem
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val getTransactionsUseCase: GetTransactionsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<TransactionScreenState>(TransactionScreenState.Initial)
    val state: StateFlow<TransactionScreenState> = _state.asStateFlow()

    init {
        getTransactions()
    }

    fun getTransactions() {
        _state.value = TransactionScreenState.Loading
        viewModelScope.launch {
            getTransactionsUseCase.invoke().onSuccess { data ->
                _state.value = TransactionScreenState.Success(data = data)
            }.onFailure {
                _state.value = TransactionScreenState.Error(message = "Something went wrong")
            }
        }
    }

}