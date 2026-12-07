package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class CareCoverSemanticColors(
    val tier1Container: Color,
    val tier1Content: Color,
    val tier2Container: Color,
    val tier2Content: Color,
    val outOfNetworkContainer: Color,
    val outOfNetworkContent: Color,
    val cardBorderWidth: Dp,
    val isHighContrast: Boolean,
    val textScaleMode: TextScaleMode
)

val LocalCareCoverColors = staticCompositionLocalOf {
    CareCoverSemanticColors(
        tier1Container = MintSecondaryContainer,
        tier1Content = MintOnSecondaryContainer,
        tier2Container = AmberTertiaryContainer,
        tier2Content = AmberOnTertiaryContainer,
        outOfNetworkContainer = CoralErrorContainer,
        outOfNetworkContent = CoralOnErrorContainer,
        cardBorderWidth = 1.dp,
        isHighContrast = false,
        textScaleMode = TextScaleMode.STANDARD
    )
}

private val StandardLightColorScheme = lightColorScheme(
    primary = TealPrimary,
    onPrimary = TealOnPrimary,
    primaryContainer = TealPrimaryContainer,
    onPrimaryContainer = TealOnPrimaryContainer,
    secondary = MintSecondary,
    onSecondary = MintOnSecondary,
    secondaryContainer = MintSecondaryContainer,
    onSecondaryContainer = MintOnSecondaryContainer,
    tertiary = AmberTertiary,
    onTertiary = AmberOnTertiary,
    tertiaryContainer = AmberTertiaryContainer,
    onTertiaryContainer = AmberOnTertiaryContainer,
    background = AlabasterBackground,
    onBackground = AlabasterOnBackground,
    surface = SurfaceWhite,
    onSurface = AlabasterOnBackground,
    surfaceVariant = SurfaceMuted,
    onSurfaceVariant = OnSurfaceVariantMuted,
    surfaceContainerLowest = SurfaceWhite,
    surfaceContainerLow = AlabasterBackground,
    surfaceContainer = SurfaceMuted,
    surfaceContainerHigh = SurfaceHigh,
    outline = OutlineSubtle,
    outlineVariant = OutlineVariantSubtle,
    error = CoralError,
    onError = CoralOnError,
    errorContainer = CoralErrorContainer,
    onErrorContainer = CoralOnErrorContainer
)

private val StandardDarkColorScheme = darkColorScheme(
    primary = DarkTealPrimary,
    onPrimary = DarkTealOnPrimary,
    primaryContainer = DarkTealPrimaryContainer,
    onPrimaryContainer = DarkTealOnPrimaryContainer,
    secondary = DarkMintSecondary,
    onSecondary = DarkMintOnSecondary,
    secondaryContainer = DarkMintSecondaryContainer,
    onSecondaryContainer = DarkMintOnSecondaryContainer,
    tertiary = DarkAmberTertiary,
    onTertiary = DarkAmberOnTertiary,
    tertiaryContainer = DarkAmberTertiaryContainer,
    onTertiaryContainer = DarkAmberOnTertiaryContainer,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnBackground,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainerLowest = DarkBackground,
    surfaceContainerLow = DarkSurface,
    surfaceContainer = DarkSurfaceVariant,
    surfaceContainerHigh = Color(0xFF283A3F),
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFF9DEDC)
)

private val HighContrastLightColorScheme = lightColorScheme(
    primary = HighContrastLightPrimary,
    onPrimary = Color.White,
    primaryContainer = HighContrastLightContainer,
    onPrimaryContainer = HighContrastLightOnText,
    secondary = Color(0xFF004D3B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFC8F7E5),
    onSecondaryContainer = HighContrastLightOnText,
    tertiary = Color(0xFF6D3E00),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFDFB0),
    onTertiaryContainer = HighContrastLightOnText,
    background = HighContrastLightBackground,
    onBackground = HighContrastLightOnText,
    surface = HighContrastLightSurface,
    onSurface = HighContrastLightOnText,
    surfaceVariant = Color(0xFFE8F0F1),
    onSurfaceVariant = HighContrastLightOnText,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF5FAFA),
    surfaceContainer = Color(0xFFE6F0F1),
    surfaceContainerHigh = Color(0xFFD8E6E8),
    outline = HighContrastLightOutline,
    outlineVariant = HighContrastLightOutline,
    error = Color(0xFF8C0009),
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF000000)
)

private val HighContrastDarkColorScheme = darkColorScheme(
    primary = HighContrastDarkPrimary,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF005A66),
    onPrimaryContainer = Color.White,
    secondary = Color(0xFF7FFFD4),
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF004D3B),
    onSecondaryContainer = Color.White,
    tertiary = Color(0xFFFFD180),
    onTertiary = Color.Black,
    tertiaryContainer = Color(0xFF663C00),
    onTertiaryContainer = Color.White,
    background = HighContrastDarkBackground,
    onBackground = HighContrastDarkOnText,
    surface = HighContrastDarkSurface,
    onSurface = HighContrastDarkOnText,
    surfaceVariant = Color(0xFF182225),
    onSurfaceVariant = Color.White,
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color(0xFF0B1113),
    surfaceContainer = Color(0xFF151F22),
    surfaceContainerHigh = Color(0xFF202D31),
    outline = HighContrastDarkOutline,
    outlineVariant = HighContrastDarkOutline,
    error = Color(0xFFFFB4AB),
    onError = Color.Black,
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color.White
)

val CareCoverShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun CareCoverTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    highContrast: Boolean = false,
    textScaleMode: TextScaleMode = TextScaleMode.STANDARD,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        highContrast && darkTheme -> HighContrastDarkColorScheme
        highContrast && !darkTheme -> HighContrastLightColorScheme
        darkTheme -> StandardDarkColorScheme
        else -> StandardLightColorScheme
    }

    val semanticColors = if (darkTheme) {
        CareCoverSemanticColors(
            tier1Container = if (highContrast) Color(0xFF004D3B) else DarkMintSecondaryContainer,
            tier1Content = if (highContrast) Color.White else DarkMintOnSecondaryContainer,
            tier2Container = if (highContrast) Color(0xFF663C00) else DarkAmberTertiaryContainer,
            tier2Content = if (highContrast) Color.White else DarkAmberOnTertiaryContainer,
            outOfNetworkContainer = Color(0xFF8C1D18),
            outOfNetworkContent = Color.White,
            cardBorderWidth = if (highContrast) 2.dp else 1.dp,
            isHighContrast = highContrast,
            textScaleMode = textScaleMode
        )
    } else {
        CareCoverSemanticColors(
            tier1Container = if (highContrast) Color(0xFFC8F7E5) else MintSecondaryContainer,
            tier1Content = if (highContrast) Color.Black else MintOnSecondaryContainer,
            tier2Container = if (highContrast) Color(0xFFFFDFB0) else AmberTertiaryContainer,
            tier2Content = if (highContrast) Color.Black else AmberOnTertiaryContainer,
            outOfNetworkContainer = if (highContrast) Color(0xFFFFDAD6) else CoralErrorContainer,
            outOfNetworkContent = if (highContrast) Color.Black else CoralOnErrorContainer,
            cardBorderWidth = if (highContrast) 2.dp else 1.dp,
            isHighContrast = highContrast,
            textScaleMode = textScaleMode
        )
    }

    CompositionLocalProvider(LocalCareCoverColors provides semanticColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = buildCareCoverTypography(textScaleMode),
            shapes = CareCoverShapes,
            content = content
        )
    }
}
