package com.example.currencyconverter.presentation.screen.exchangeScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.currencyconverter.R
import com.example.currencyconverter.presentation.component.CustomButton
import com.example.currencyconverter.presentation.component.ExchangeItem
import com.example.currencyconverter.presentation.item.CurrencyItem
import com.example.currencyconverter.presentation.navigation.Routes
import com.example.currencyconverter.presentation.screen.stateScreen.LoadingScreen
import com.example.currencyconverter.presentation.theme.ThemeConstants

@Composable
fun ExchangeScreen(
    navController: NavController,
    viewModel: ExchangeViewModel = hiltViewModel()
) {
    val firstCurrency =
        navController.previousBackStackEntry?.savedStateHandle?.get<CurrencyItem>("firstCurrency")
    val secondCurrency =
        navController.previousBackStackEntry?.savedStateHandle?.get<CurrencyItem>("secondCurrency")

    val state = viewModel.state.collectAsState()

    when (val currentState = state.value) {

        is ExchangeScreenState.Initial -> Unit

        is ExchangeScreenState.Error -> {
            Snackbar {
                Text(text = currentState.message)
            }
        }

        is ExchangeScreenState.Loading -> LoadingScreen()

        is ExchangeScreenState.Success -> {
            navController.navigate(Routes.TRANSACTION_SCREEN)
        }

    }

    Column(
        modifier = Modifier.padding(ThemeConstants.PADDING_MEDIUM),
        verticalArrangement = Arrangement.spacedBy(ThemeConstants.PADDING_MEDIUM),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "${firstCurrency?.currencyName} to ${secondCurrency?.currencyName}",
            modifier = Modifier
                .fillMaxWidth()
                .padding(ThemeConstants.PADDING_MEDIUM),
            style = MaterialTheme.typography.displayMedium,
            textAlign = TextAlign.Center
        )

        ExchangeItem(currency = firstCurrency)

        ExchangeItem(currency = secondCurrency, isPositive = false)

        CustomButton(
            text = stringResource(R.string.exchange),
            onClick = {
                viewModel.exchangeCurrencies(firstCurrency, secondCurrency)
            },
        )
    }

}
