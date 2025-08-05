package com.example.currencyconverter.presentation.screen.currencyScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.currencyconverter.R
import com.example.currencyconverter.presentation.component.CurrencyListItem
import com.example.currencyconverter.presentation.item.CurrencyItem
import com.example.currencyconverter.presentation.navigation.Routes
import com.example.currencyconverter.presentation.theme.ThemeConstants

@Composable
fun ContentScreen(
    navController: NavController,
    currencyList: List<CurrencyItem>,
    onCurrencySelected: (String) -> Unit,
    onValueChange: (String, Double) -> Unit,
) {
    var isExchange by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(ThemeConstants.PADDING_MEDIUM)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            IconButton(
                onClick = {
                    isExchange = false
                    navController.navigate(route = Routes.CURRENCY_SCREEN)
                },
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "refresh",
                )
            }

            Text(
                text = stringResource(R.string.currency_screen),
                modifier = Modifier
                    .padding(ThemeConstants.PADDING_MEDIUM),
                style = MaterialTheme.typography.displayMedium,
            )

            IconButton(
                onClick = {
                    navController.navigate(Routes.TRANSACTION_SCREEN)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "transactions",
                )
            }
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(ThemeConstants.PADDING_MEDIUM)
        ) {

            itemsIndexed(currencyList) { index, currency ->
                CurrencyListItem(
                    modifier = Modifier,
                    currencyItem = currency,
                    index = index,
                    onClick = { currencyCode ->
                        if (isExchange) {
                            navController.currentBackStackEntry?.savedStateHandle?.apply {
                                set("firstCurrency", currencyList[0])
                                set("secondCurrency", currencyList[index])
                            }
                            navController.navigate(Routes.EXCHANGE_SCREEN)
                        } else {
                            onCurrencySelected(currencyCode)
                        }
                    },
                    onValueChange = { code, value ->
                        onValueChange(code, value.toDouble())
                        isExchange = true
                    }
                )
            }
        }
    }
}