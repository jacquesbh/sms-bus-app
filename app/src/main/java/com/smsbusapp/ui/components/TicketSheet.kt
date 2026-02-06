package com.smsbusapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.smsbusapp.R
import com.smsbusapp.domain.BusDestination
import com.smsbusapp.domain.BusLine
import com.smsbusapp.domain.SmsConfig
import com.smsbusapp.ui.theme.SoftInk
import com.smsbusapp.ui.theme.SunGold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TicketSheet(
    line: BusLine?,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    selectedDestination: BusDestination?,
    quantity: Int,
    onDestinationSelected: (BusDestination) -> Unit,
    onQuantityChange: (Int) -> Unit,
    onSend: () -> Unit,
    hasPermission: Boolean
) {
    if (line == null) return

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.sheet_title, line.number),
                style = MaterialTheme.typography.titleLarge,
                color = SoftInk
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = stringResource(R.string.sheet_favorite_label),
                    style = MaterialTheme.typography.labelLarge,
                    color = SoftInk.copy(alpha = 0.7f)
                )
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Star else Icons.Outlined.StarBorder,
                        contentDescription = "Favori",
                        tint = if (isFavorite) SunGold else SoftInk.copy(alpha = 0.5f)
                    )
                }
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = stringResource(R.string.sheet_destination_title),
                style = MaterialTheme.typography.bodyMedium,
                color = SoftInk.copy(alpha = 0.7f)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                line.destinations.forEach { destination ->
                    FilterChip(
                        selected = destination == selectedDestination,
                        onClick = { onDestinationSelected(destination) },
                        label = { Text(destination.name) }
                    )
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = stringResource(R.string.sheet_quantity_title),
                style = MaterialTheme.typography.bodyMedium,
                color = SoftInk.copy(alpha = 0.7f)
            )
            QuantityStepper(
                quantity = quantity,
                onQuantityChange = onQuantityChange
            )
            Text(
                text = stringResource(R.string.sheet_quantity_max, SmsConfig.maxTickets),
                style = MaterialTheme.typography.labelLarge,
                color = SoftInk.copy(alpha = 0.6f)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onSend,
            enabled = hasPermission,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (hasPermission) {
                    stringResource(R.string.sheet_send_button)
                } else {
                    stringResource(R.string.sheet_permission_button)
                }
            )
        }
    }
}

@Composable
private fun QuantityStepper(
    quantity: Int,
    onQuantityChange: (Int) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StepButton(label = "-", enabled = quantity > 1) {
            onQuantityChange((quantity - 1).coerceAtLeast(1))
        }
        Text(
            text = quantity.toString(),
            style = MaterialTheme.typography.titleLarge,
            color = SoftInk
        )
        StepButton(label = "+", enabled = quantity < SmsConfig.maxTickets) {
            onQuantityChange((quantity + 1).coerceAtMost(SmsConfig.maxTickets))
        }
    }
}

@Composable
private fun StepButton(
    label: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = SunGold,
            contentColor = SoftInk
        )
    ) {
        Text(text = label)
    }
}
