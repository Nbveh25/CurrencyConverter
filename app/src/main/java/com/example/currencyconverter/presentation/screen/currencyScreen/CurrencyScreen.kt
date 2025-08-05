package com.example.currencyconverter.presentation.screen.currencyScreen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.currencyconverter.presentation.screen.stateScreen.ErrorScreen
import com.example.currencyconverter.presentation.screen.stateScreen.LoadingScreen
import com.example.currencyconverter.presentation.theme.CurrencyConverterTheme

@Composable
fun CurrencyScreen(
    navController: NavController,
    viewModel: CurrencyViewModel = hiltViewModel()
) {
    val state = viewModel.state.collectAsState()

    when (val currentState = state.value) {
        is CurrencyScreenState.Initial -> {
            Unit
        }

        is CurrencyScreenState.Loading -> {
            LoadingScreen()
        }

        is CurrencyScreenState.Error -> {
            ErrorScreen(
                message = currentState.message,
                onRetry = viewModel.getRateList("EUR", 1.0)
            )
        }

        is CurrencyScreenState.Success -> {
            ContentScreen(
                navController = navController,
                currencyList = currentState.data,
                onCurrencySelected = { currencyCode ->
                    viewModel.getRateList(currencyCode, 1.0)
                },
                onValueChange = { currencyCode, newValue ->
                    viewModel.updateRateList(currencyCode, newValue)
                },
            )
        }

    }
}



@Composable
@Preview
private fun Preview() {
    CurrencyConverterTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) { paddingValues ->
            Surface(
                modifier = Modifier.padding(paddingValues)
            ) {
            }
        }
    }
}