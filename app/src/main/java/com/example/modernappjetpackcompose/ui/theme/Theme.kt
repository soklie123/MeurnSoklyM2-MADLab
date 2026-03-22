// ui/theme/Theme.kt
package com.example.modernappjetpackcompose.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val GreenFreshColorScheme = lightColorScheme(
    primary        = Green500,
    onPrimary      = NeutralWhite,
    primaryContainer   = Green100,
    onPrimaryContainer = Green900,
    secondary      = Green300,
    background     = NeutralWhite,
    surface        = NeutralWhite,
    onBackground   = NeutralDark,
    onSurface      = NeutralDark
)

@Composable
fun ModernAppJetpackComposeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = GreenFreshColorScheme,
        typography  = Typography,
        content     = content
    )
}