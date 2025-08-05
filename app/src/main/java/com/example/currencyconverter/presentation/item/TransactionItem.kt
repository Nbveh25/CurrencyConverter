package com.example.currencyconverter.presentation.item

import com.example.currencyconverter.domain.entity.TransactionModel
import java.time.LocalDateTime

class TransactionItem(
    val from: String,
    val to: String,
    val fromAmount: Double,
    val toAmount: Double,
    val dateTime: LocalDateTime
)

fun TransactionModel.toItem() = TransactionItem(
    from = from,
    to = to,
    fromAmount = fromAmount,
    toAmount = toAmount,
    dateTime = dateTime
)

fun TransactionItem.toModel() = TransactionModel(
    from = from,
    to = to,
    fromAmount = fromAmount,
    toAmount = toAmount,
    dateTime = dateTime
)

