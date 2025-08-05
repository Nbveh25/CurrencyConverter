package com.example.currencyconverter.data.dataSource.repository

import android.util.Log
import com.example.currencyconverter.data.dataSource.room.account.dao.AccountDao
import com.example.currencyconverter.domain.entity.CurrencyModel
import com.example.currencyconverter.domain.repository.AccountRepository
import com.example.currencyconverter.domain.repository.RateRepository

class AccountRepositoryImpl(
    private val accountDao: AccountDao,
    private val rateRepository: RateRepository
) : AccountRepository {

    override suspend fun getAvailableCurrencies(
        targetCurrencyCode: String,
        targetAmount: Double
    ): List<CurrencyModel> {

        val allCurrencies = rateRepository.getRates(targetCurrencyCode, targetAmount)

        val accounts = accountDao.getAll()

        val availableCurrencies = allCurrencies.filter { currency ->
            val account = accounts.find { it.code == currency.currencyCode }
            if (account != null) {
                Log.d("AccountRepositoryImpl", "account: $account")
                if (currency.currencyCode == targetCurrencyCode) {
                    targetAmount <= account.amount
                } else {
                    val requiredAmount = targetAmount * currency.value
                    account.amount >= requiredAmount
                }
            } else {
                currency.currencyCode == targetCurrencyCode
            }
        }
        return availableCurrencies
    }

    override suspend fun addAccount(currency: CurrencyModel) {
        accountDao.addAccountByCurrency(
            currencyCode = currency.currencyCode,
            amount = currency.value
        )
    }

    override suspend fun subAccount(currency: CurrencyModel): Boolean {
        return accountDao.safeSubtract(
            currencyCode = currency.currencyCode,
            amount = currency.value
        )
    }

}

