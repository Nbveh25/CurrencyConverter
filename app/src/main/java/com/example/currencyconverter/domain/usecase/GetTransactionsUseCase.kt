package com.example.currencyconverter.domain.usecase

import com.example.currencyconverter.domain.repository.TransactionRepository
import com.example.currencyconverter.presentation.item.toItem
import jakarta.inject.Inject

class GetTransactionsUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    suspend operator fun invoke() = runCatching {
        transactionRepository.getTransactions().map { it.toItem() }
    }
}