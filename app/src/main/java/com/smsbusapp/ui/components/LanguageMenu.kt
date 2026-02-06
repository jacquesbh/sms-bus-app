package com.smsbusapp.ui.components

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.os.LocaleListCompat

data class LanguageOption(
    val tag: String,
    val label: String
)

@Composable
fun LanguageMenu(
    modifier: Modifier = Modifier
) {
    val options = remember {
        listOf(
            LanguageOption("fr", "FR"),
            LanguageOption("en", "EN"),
            LanguageOption("de", "DE"),
            LanguageOption("es", "ES"),
            LanguageOption("pt", "PT"),
            LanguageOption("it", "IT")
        )
    }

    val currentTag = AppCompatDelegate.getApplicationLocales().toLanguageTags().ifBlank { "fr" }
    val currentOption = options.firstOrNull { currentTag.startsWith(it.tag) } ?: options.first()
    var expanded by remember { mutableStateOf(false) }

    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = { expanded = true }) {
            Text(text = currentOption.label, style = MaterialTheme.typography.titleMedium)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option.label) },
                    onClick = {
                        AppCompatDelegate.setApplicationLocales(
                            LocaleListCompat.forLanguageTags(option.tag)
                        )
                        expanded = false
                    }
                )
            }
        }
    }
}
