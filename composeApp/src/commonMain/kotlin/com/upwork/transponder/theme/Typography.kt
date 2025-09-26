package com.upwork.transponder.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import transponder.composeapp.generated.resources.Res
import transponder.composeapp.generated.resources.bold
import transponder.composeapp.generated.resources.medium
import transponder.composeapp.generated.resources.regular
import transponder.composeapp.generated.resources.semibold

val InterFontFamily @Composable get() = FontFamily(
    Font(resource = Res.font.regular, weight = FontWeight.Normal),
    Font(resource = Res.font.medium, weight = FontWeight.Medium),
    Font(resource = Res.font.semibold, weight = FontWeight.SemiBold),
    Font(resource = Res.font.bold, weight = FontWeight.Bold)
)

val AppTypography: Typography @Composable get() = Typography(
    displayLarge = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    labelLarge = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp
    )
)