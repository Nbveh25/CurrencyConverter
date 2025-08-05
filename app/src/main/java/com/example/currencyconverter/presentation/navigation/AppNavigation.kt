package com.example.currencyconverter.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.currencyconverter.presentation.screen.currencyScreen.CurrencyScreen
import com.example.currencyconverter.presentation.screen.exchangeScreen.ExchangeScreen
import com.example.currencyconverter.presentation.screen.transationScreen.TransactionScreen

@Composable
fun AppNavigation(
    startDestination: String = Routes.CURRENCY_SCREEN,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        composable(route = Routes.CURRENCY_SCREEN) {
            CurrencyScreen(navController)
        }

        composable(route = Routes.EXCHANGE_SCREEN) {
            ExchangeScreen(navController)
        }

        composable(route = Routes.TRANSACTION_SCREEN) {
            TransactionScreen(navController)
        }
    }
}