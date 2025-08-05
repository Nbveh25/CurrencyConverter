package com.example.currencyconverter.domain.entity

import androidx.compose.runtime.Immutable
import java.time.LocalDateTime

@Immutable
class TransactionModel(
    val from: String,
    val to: String,
    val fromAmount: Double,
    val toAmount: Double,
    val dateTime: LocalDateTime
)
