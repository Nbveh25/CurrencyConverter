package com.example.currencyconverter.presentation.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.currencyconverter.presentation.item.CurrencyItem
import com.example.currencyconverter.presentation.item.TransactionItem
import com.example.currencyconverter.presentation.theme.CurrencyConverterTheme
import com.example.currencyconverter.presentation.theme.Shapes
import com.example.currencyconverter.presentation.theme.ThemeConstants
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun TransactionListItem(
    transaction: TransactionItem,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = ThemeConstants.PADDING_MEDIUM, vertical = ThemeConstants.PADDING_SMALL),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(ThemeConstants.PADDING_MEDIUM)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.spacedBy(ThemeConstants.PADDING_XSMALL)
                ) {
                    Text(
                        text = "${"%.2f".format(transaction.fromAmount)} ${transaction.from}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "→ ${"%.2f".format(transaction.toAmount)} ${transaction.to}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Text(
                    text = transaction.dateTime.format(
                        DateTimeFormatter.ofPattern("dd MMM HH:mm")
                            .withLocale(Locale.getDefault())
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
    }
}

@Composable
fun CurrencyListItem(
    modifier: Modifier = Modifier,
    currencyItem: CurrencyItem,
    index: Int,
    onClick: (String) -> Unit,
    onValueChange: (String, String) -> Unit
) {

    Card(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .clickable {
                onClick(currencyItem.currencyCode)
            }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // FlagIcon
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                FlagIcon(
                    modifier = Modifier.padding(
                        vertical = ThemeConstants.PADDING_XSMALL,
                        horizontal = ThemeConstants.PADDING_SMALL
                    ),
                    flagUrl = currencyItem.flagUrl
                )
                // Headers
                Column {
                    Text(text = currencyItem.currencyCode)
                    Text(text = currencyItem.currencyName)
                    Text(
                        text = "Balance: %.2f".format(currencyItem.balance),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            // Balance
            if (index == 0) {
                Row(
                    modifier = Modifier
                        .width(104.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    CurrencyTextField(
                        modifier = Modifier.fillMaxWidth(),
                        currencyCode = currencyItem.currencyCode,
                        currencyBalance = currencyItem.value.toString(),
                        onValueChange = onValueChange
                    )
                }
            } else {
                Text(
                    modifier = Modifier
                        .padding(vertical = ThemeConstants.PADDING_XLARGE)
                        .padding(end = 56.dp),
                    text = "%.2f".format(currencyItem.value),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
fun ExchangeItem(
    currency: CurrencyItem?,
    isPositive: Boolean = true
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .clickable {

            }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // FlagIcon
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                FlagIcon(
                    modifier = Modifier.padding(
                        vertical = ThemeConstants.PADDING_XSMALL,
                        horizontal = ThemeConstants.PADDING_SMALL
                    ),
                    flagUrl = currency?.flagUrl ?: "Unknown flag"
                )

                // Headers
                Column {
                    Text(text = currency?.currencyCode ?: "Unknown code")
                    Text(text = currency?.currencyName ?: "Unknown name")
                }
            }

            // Balance
            Text(
                modifier = Modifier
                    .padding(vertical = ThemeConstants.PADDING_XLARGE)
                    .padding(end = 56.dp),
                text = if (isPositive) "+" + "%.2f".format(
                    currency?.value ?: 0.0
                ) else "-" + "%.2f".format(
                    currency?.value ?: 0.0
                ),
                style = MaterialTheme.typography.bodyMedium
            )

        }
    }
}

@Composable
fun FlagIcon(
    flagUrl: String,
    modifier: Modifier = Modifier,
    size: Dp = ThemeConstants.FLAG_SIZE
) {
    AsyncImage(
        model = flagUrl,
        contentDescription = "$flagUrl Flag",
        modifier = modifier.size(size)
    )

}

@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = Shapes.medium,
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(
                vertical = ThemeConstants.PADDING_SMALL
            ),
            textAlign = TextAlign.Center
        )
    }
}


@Composable
@Preview
private fun Preview() {
    CurrencyConverterTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) { paddingValues ->
            Surface(
                modifier = Modifier.padding(paddingValues)
            ) {

            }
        }
    }
}