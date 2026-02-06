package com.smsbusapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import com.smsbusapp.R

private val fontProvider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

private val SmsBusFontFamily = FontFamily(
    Font(
        googleFont = GoogleFont("Sora"),
        fontProvider = fontProvider,
        weight = FontWeight.Normal
    ),
    Font(
        googleFont = GoogleFont("Sora"),
        fontProvider = fontProvider,
        weight = FontWeight.SemiBold
    )
)

val SmsBusTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = SmsBusFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 34.sp
    ),
    titleLarge = TextStyle(
        fontFamily = SmsBusFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp
    ),
    titleMedium = TextStyle(
        fontFamily = SmsBusFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = SmsBusFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = SmsBusFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    labelLarge = TextStyle(
        fontFamily = SmsBusFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp
    )
)
