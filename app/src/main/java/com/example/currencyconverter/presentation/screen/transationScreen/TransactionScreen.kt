package com.example.currencyconverter.presentation.screen.transationScreen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.currencyconverter.presentation.screen.stateScreen.ErrorScreen
import com.example.currencyconverter.presentation.screen.stateScreen.LoadingScreen

@Composable
fun TransactionScreen(
    navController: NavController,
    viewModel: TransactionViewModel = hiltViewModel()
) {
    val state = viewModel.state.collectAsState()

    when(val currentState = state.value) {
        is TransactionScreenState.Initial -> {
            Unit
        }

        is TransactionScreenState.Loading -> {
            LoadingScreen()
        }

        is TransactionScreenState.Error -> {
            ErrorScreen(
                message = currentState.message,
                onRetry = viewModel.getTransactions()
            )
        }

        is TransactionScreenState.Success -> {
            ContentScreen(
                transactionList = currentState.data
            )
        }
    }
}
