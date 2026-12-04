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
  primary = BdGreenPrimary,
  onPrimary = Color.White,
  primaryContainer = BdMintSurface,
  onPrimaryContainer = BdGreenDeep,
  secondary = BdCrimson,
  onSecondary = Color.White,
  secondaryContainer = BdCrimsonContainer,
  onSecondaryContainer = BdCrimsonDark,
  tertiary = BdGold,
  onTertiary = Color.White,
  tertiaryContainer = BdGoldContainer,
  onTertiaryContainer = Color(0xFF472F00),
  background = BdCanvasLight,
  onBackground = BdTextPrimaryLight,
  surface = BdCardLight,
  onSurface = BdTextPrimaryLight,
  surfaceVariant = Color(0xFFEAF2EE),
  onSurfaceVariant = BdTextSecondaryLight,
  outline = BdOutlineLight,
  outlineVariant = Color(0xFFE3ECE7)
)

private val DarkColorScheme = darkColorScheme(
  primary = BdGreenLightAccent,
  onPrimary = Color(0xFF003828),
  primaryContainer = BdGreenContainerDark,
  onPrimaryContainer = Color(0xFFAEF3D7),
  secondary = BdCrimsonLightAccent,
  onSecondary = Color(0xFF5D0011),
  secondaryContainer = BdCrimsonContainerDark,
  onSecondaryContainer = Color(0xFFFFD9DC),
  tertiary = Color(0xFFF5C86A),
  onTertiary = Color(0xFF422C00),
  tertiaryContainer = Color(0xFF5A3F00),
  onTertiaryContainer = Color(0xFFFFE6B3),
  background = BdCanvasDark,
  onBackground = BdTextPrimaryDark,
  surface = BdCardDark,
  onSurface = BdTextPrimaryDark,
  surfaceVariant = BdSurfaceVariantDark,
  onSurfaceVariant = BdTextSecondaryDark,
  outline = BdOutlineDark,
  outlineVariant = Color(0xFF21382F)
)

private val AppShapes = Shapes(
  small = RoundedCornerShape(10.dp),
  medium = RoundedCornerShape(16.dp),
  large = RoundedCornerShape(20.dp),
  extraLarge = RoundedCornerShape(26.dp)
)

@Composable
fun BdServicesTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = AppTypography,
    shapes = AppShapes,
    content = content
  )
}
