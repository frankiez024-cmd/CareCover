package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val PlusJakartaDisplayFont = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val AtkinsonLegibleFont = FontFamily(
    Font(R.font.atkinson_hyperlegible, FontWeight.Normal),
    Font(R.font.atkinson_hyperlegible, FontWeight.Medium),
    Font(R.font.atkinson_hyperlegible, FontWeight.SemiBold),
    Font(R.font.atkinson_hyperlegible, FontWeight.Bold)
)

enum class TextScaleMode(val label: String, val scale: Float, val shortLabel: String) {
    STANDARD("Standard", 1.0f, "A"),
    LARGE("Large", 1.28f, "A+"),
    EXTRA_LARGE("Extra Large", 1.56f, "A++")
}

fun buildCareCoverTypography(scaleMode: TextScaleMode): Typography {
    val s = scaleMode.scale
    return Typography(
        displayLarge = TextStyle(
            fontFamily = PlusJakartaDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = (32 * s).sp,
            lineHeight = (38 * s).sp,
            letterSpacing = (-0.25).sp
        ),
        headlineLarge = TextStyle(
            fontFamily = PlusJakartaDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = (26 * s).sp,
            lineHeight = (32 * s).sp
        ),
        headlineMedium = TextStyle(
            fontFamily = PlusJakartaDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = (22 * s).sp,
            lineHeight = (28 * s).sp
        ),
        headlineSmall = TextStyle(
            fontFamily = PlusJakartaDisplayFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = (20 * s).sp,
            lineHeight = (26 * s).sp
        ),
        titleLarge = TextStyle(
            fontFamily = PlusJakartaDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = (19 * s).sp,
            lineHeight = (25 * s).sp
        ),
        titleMedium = TextStyle(
            fontFamily = AtkinsonLegibleFont,
            fontWeight = FontWeight.Bold,
            fontSize = (17 * s).sp,
            lineHeight = (23 * s).sp,
            letterSpacing = 0.1.sp
        ),
        titleSmall = TextStyle(
            fontFamily = AtkinsonLegibleFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = (15 * s).sp,
            lineHeight = (21 * s).sp,
            letterSpacing = 0.1.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = AtkinsonLegibleFont,
            fontWeight = FontWeight.Normal,
            fontSize = (17 * s).sp,
            lineHeight = (25 * s).sp,
            letterSpacing = 0.25.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = AtkinsonLegibleFont,
            fontWeight = FontWeight.Normal,
            fontSize = (15 * s).sp,
            lineHeight = (22 * s).sp,
            letterSpacing = 0.2.sp
        ),
        bodySmall = TextStyle(
            fontFamily = AtkinsonLegibleFont,
            fontWeight = FontWeight.Normal,
            fontSize = (13.5f * s).sp,
            lineHeight = (19 * s).sp,
            letterSpacing = 0.2.sp
        ),
        labelLarge = TextStyle(
            fontFamily = AtkinsonLegibleFont,
            fontWeight = FontWeight.Bold,
            fontSize = (15 * s).sp,
            lineHeight = (20 * s).sp,
            letterSpacing = 0.15.sp
        ),
        labelMedium = TextStyle(
            fontFamily = AtkinsonLegibleFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = (13.5f * s).sp,
            lineHeight = (18 * s).sp,
            letterSpacing = 0.2.sp
        ),
        labelSmall = TextStyle(
            fontFamily = AtkinsonLegibleFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = (12 * s).sp,
            lineHeight = (16 * s).sp,
            letterSpacing = 0.3.sp
        )
    )
}
