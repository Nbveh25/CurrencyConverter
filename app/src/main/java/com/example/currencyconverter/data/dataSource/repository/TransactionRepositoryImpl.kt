package com.example.currencyconverter.data.dataSource.repository

import androidx.sqlite.SQLiteException
import com.example.currencyconverter.data.dataSource.room.transaction.dao.TransactionDao
import com.example.currencyconverter.data.dataSource.room.transaction.dbo.TransactionDbo
import com.example.currencyconverter.data.dataSource.room.transaction.dbo.toModel
import com.example.currencyconverter.domain.entity.TransactionModel
import com.example.currencyconverter.domain.repository.TransactionRepository

class TransactionRepositoryImpl(
    private val transactionDao: TransactionDao
) : TransactionRepository {
    override suspend fun saveTransaction(
        transaction: TransactionModel
    ) {
        try {
            val transactionDbo = TransactionDbo(
                from = transaction.from,
                to = transaction.to,
                fromAmount = transaction.fromAmount,
                toAmount = transaction.toAmount,
                dateTime = transaction.dateTime
            )
            transactionDao.saveTransaction(transactionDbo)
        } catch (e: SQLiteException) {
            e.printStackTrace()
        }
    }

    override suspend fun getTransactions(): List<TransactionModel> {
        var transactions: List<TransactionModel> = emptyList()
        try {
            transactions = transactionDao.getAll().map { it ->
                it.toModel()
            }
        } catch (e: SQLiteException) {
            e.printStackTrace()
        }
        return transactions
    }
}