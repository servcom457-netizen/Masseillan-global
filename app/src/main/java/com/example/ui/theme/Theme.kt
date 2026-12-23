package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = BrandCobalt,
    onPrimary = PureWhite,
    primaryContainer = PrimaryContainerBlue,
    onPrimaryContainer = BrandMidnight,
    secondary = BrandElectricCyan,
    onSecondary = PureWhite,
    secondaryContainer = SecondaryContainerBlue,
    onSecondaryContainer = BrandMidnight,
    tertiary = BrandMidnight,
    onTertiary = PureWhite,
    tertiaryContainer = TertiaryContainerBlue,
    onTertiaryContainer = BrandMidnight,
    background = IceWhite,
    onBackground = TextPrimaryLight,
    surface = PureWhite,
    onSurface = TextPrimaryLight,
    surfaceVariant = SoftBlueSurface,
    onSurfaceVariant = TextSecondaryLight,
    outline = BorderLight,
    outlineVariant = BorderSubtleLight
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = PrimaryContainerBlue,
    secondary = BrandSkyGlow,
    onSecondary = OnPrimaryDark,
    secondaryContainer = BrandMidnight,
    onSecondaryContainer = SecondaryContainerBlue,
    tertiary = BrandSkyGlow,
    onTertiary = OnPrimaryDark,
    tertiaryContainer = SurfaceVariantDark,
    onTertiaryContainer = TextPrimaryDark,
    background = BrandDeepNavy,
    onBackground = TextPrimaryDark,
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = TextSecondaryDark,
    outline = BorderDark,
    outlineVariant = BorderSubtleDark
)

val MasseillanShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun MasseillanGlobalTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MasseillanTypography,
        shapes = MasseillanShapes,
        content = content
    )
}
