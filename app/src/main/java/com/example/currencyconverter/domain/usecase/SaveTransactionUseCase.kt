package com.example.currencyconverter.domain.usecase

import com.example.currencyconverter.domain.entity.TransactionModel
import com.example.currencyconverter.domain.repository.TransactionRepository
import jakarta.inject.Inject

class SaveTransactionUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    suspend operator fun invoke(
        from: String,
        to: String,
        fromAmount: Double,
        toAmount: Double,
    ) {
        transactionRepository.saveTransaction(
            transaction = TransactionModel(
                from = from,
                to = to,
                fromAmount = fromAmount,
                toAmount = toAmount,
                dateTime = java.time.LocalDateTime.now()
            )
        )
    }
}