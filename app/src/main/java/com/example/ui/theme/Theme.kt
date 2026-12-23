package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = PersianTeal,
    onPrimary = Color.White,
    primaryContainer = SoftSeafoam,
    onPrimaryContainer = OnSoftSeafoam,
    secondary = WarmSaffron,
    onSecondary = Color.White,
    secondaryContainer = ApricotCream,
    onSecondaryContainer = OnApricotCream,
    tertiary = OliveSuccess,
    onTertiary = Color.White,
    tertiaryContainer = SoftSage,
    onTertiaryContainer = OnSoftSage,
    error = WarmError,
    onError = Color.White,
    errorContainer = SoftCoral,
    onErrorContainer = OnSoftCoral,
    background = IvoryBackground,
    onBackground = EspressoInk,
    surface = SoftPaperSurface,
    onSurface = EspressoInk,
    surfaceVariant = WarmSandVariant,
    onSurfaceVariant = SlateInk,
    outline = WarmBorder,
    outlineVariant = WarmBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkInk,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkInk,
    tertiary = Color(0xFF7CD49E),
    onTertiary = Color(0xFF0A391E),
    tertiaryContainer = Color(0xFF1A4A2D),
    onTertiaryContainer = DarkInk,
    error = Color(0xFFF29692),
    onError = Color(0xFF5A1613),
    errorContainer = Color(0xFF5C2320),
    onErrorContainer = DarkInk,
    background = DarkBackground,
    onBackground = DarkInk,
    surface = DarkSurface,
    onSurface = DarkInk,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkMutedInk,
    outline = DarkBorder,
    outlineVariant = DarkBorder
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun AsanZabanTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    fontScaleMultiplier: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val typography = buildAppTypography(fontScaleMultiplier)

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        shapes = AppShapes,
        content = content
    )
}
