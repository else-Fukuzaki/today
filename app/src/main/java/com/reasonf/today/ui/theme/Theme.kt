package com.reasonf.today.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Amber40,
    onPrimary = Neutral95,
    primaryContainer = AmberContainer40,
    onPrimaryContainer = AmberOnContainer40,
    secondary = Amber80,
    onSecondary = Neutral10,
    secondaryContainer = AmberContainer80,
    onSecondaryContainer = AmberOnContainer80,
    background = Neutral95,
    onBackground = Neutral10,
    surface = Neutral95,
    onSurface = Neutral10,
    surfaceVariant = Neutral90,
    onSurfaceVariant = NeutralVariant30,
    outline = NeutralVariant70,
    error = ErrorRed,
    onError = Neutral95,
    errorContainer = ErrorRedContainer,
    onErrorContainer = Neutral10,
)

@Composable
fun ToDayTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content,
    )
}
