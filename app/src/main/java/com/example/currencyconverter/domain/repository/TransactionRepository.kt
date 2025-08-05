package com.example.currencyconverter.domain.repository

import com.example.currencyconverter.domain.entity.TransactionModel

interface TransactionRepository {

    suspend fun saveTransaction(transaction: TransactionModel)

    suspend fun getTransactions(): List<TransactionModel>
    
}