package com.example.currencyconverter.presentation.component

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.currencyconverter.data.util.CurrencyResource

@Composable
fun CurrencyTextField(
    modifier: Modifier = Modifier,
    currencyCode: String,
    currencyBalance: String,
    onValueChange: (String, String) -> Unit,
) {
    var currency by rememberSaveable {
        mutableStateOf(CurrencyResource.getCurrencyInfo(currencyCode))
    }

    var currencyBalance by rememberSaveable {
        mutableStateOf(currencyBalance)
    }

    TextField(
        modifier = modifier,
        value = currencyBalance,
        onValueChange = { newValue ->
            if (newValue.isBlank()) {
                currencyBalance = ""
            } else {
                currencyBalance = newValue
                onValueChange(currency?.first ?: "Unknown code", newValue)
            }

        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            cursorColor = MaterialTheme.colorScheme.primary,
            focusedTextColor = MaterialTheme.colorScheme.onSurface,
            unfocusedTextColor = MaterialTheme.colorScheme.onSurface
        ),
        trailingIcon = {
            if (currencyBalance != "1.0") {
                IconButton(
                    onClick = {
                        currencyBalance = "1"
                        onValueChange(currency?.first ?: "Unknown code", "1")
                    },
                    modifier = Modifier.size(16.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Clear text",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        },
    )
}