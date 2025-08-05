package com.example.currencyconverter.presentation.screen.transationScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.currencyconverter.R
import com.example.currencyconverter.presentation.component.TransactionListItem
import com.example.currencyconverter.presentation.item.TransactionItem
import com.example.currencyconverter.presentation.theme.ThemeConstants

@Composable
fun ContentScreen(
    transactionList: List<TransactionItem>
) {

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(ThemeConstants.PADDING_MEDIUM)
    ) {

        item {
            Text(
                text = stringResource(R.string.transactions_screen),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(ThemeConstants.PADDING_MEDIUM),
                style = MaterialTheme.typography.displayMedium,
                textAlign = TextAlign.Center
            )
        }

        itemsIndexed(transactionList) { index, transaction ->
            TransactionListItem(
                modifier = Modifier,
                transaction = transaction,
            )
        }

    }

}