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

private val DarkColorScheme = darkColorScheme(
    primary = DarkSagePrimary,
    onPrimary = DarkOnSagePrimary,
    primaryContainer = DarkSageContainer,
    onPrimaryContainer = DarkSandText,
    secondary = DarkGoldAccent,
    onSecondary = DarkOnGoldAccent,
    secondaryContainer = DarkGoldContainer,
    onSecondaryContainer = HeroTagText,
    tertiary = RiverTealContainer,
    onTertiary = OnRiverTealContainer,
    background = DarkCampBackground,
    onBackground = DarkSandText,
    surface = DarkCampSurface,
    onSurface = DarkSandText,
    surfaceVariant = DarkCampSurfaceVariant,
    onSurfaceVariant = DarkMutedText,
    surfaceContainerLowest = DarkCampBackground,
    surfaceContainerLow = DarkCampSurface,
    surfaceContainer = DarkCampSurfaceHigh,
    surfaceContainerHigh = DarkCampSurfaceVariant,
    surfaceContainerHighest = DarkOutline,
    outline = DarkOutline,
    outlineVariant = DarkCampSurfaceVariant,
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFF9DEDC),
)

private val LightColorScheme = lightColorScheme(
    primary = SafariGreen,
    onPrimary = Color.White,
    primaryContainer = SoftSageContainer,
    onPrimaryContainer = OnSoftSage,
    secondary = SavannaGold,
    onSecondary = Color.White,
    secondaryContainer = WarmGoldContainer,
    onSecondaryContainer = OnWarmGoldContainer,
    tertiary = RiverTeal,
    onTertiary = Color.White,
    tertiaryContainer = RiverTealContainer,
    onTertiaryContainer = OnRiverTealContainer,
    background = WarmSandBackground,
    onBackground = CharcoalBark,
    surface = AlabasterCard,
    onSurface = CharcoalBark,
    surfaceVariant = WarmLimestone,
    onSurfaceVariant = MutedMoss,
    surfaceContainerLowest = AlabasterCard,
    surfaceContainerLow = SandDuneLow,
    surfaceContainer = WarmLimestone,
    surfaceContainerHigh = SandDuneHigh,
    surfaceContainerHighest = SandDuneBorder,
    outline = SandDuneBorder,
    outlineVariant = WarmLimestone,
    error = ErrorClay,
    onError = OnErrorWhite,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerLight,
)

val SavannaShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun SavannaToursTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = SavannaTypography,
        shapes = SavannaShapes,
        content = content,
    )
}
