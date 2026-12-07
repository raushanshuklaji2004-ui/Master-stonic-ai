
package com.stonic.ai.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object StonicColors {
    val DeepSpace = Color(0xFF060913)
    val SpaceSurface = Color(0xFF0E1528)
    val GlassDark = Color(0xB3131D38)
    val GlassBorderDark = Color(0x4D00E5FF)

    val NeonCyan = Color(0xFF00E5FF)
    val ElectricViolet = Color(0xFF7C4DFF)
    val CyberGreen = Color(0xFF00E676)
    val AmberGlow = Color(0xFFFFB300)
    val CrimsonGlow = Color(0xFFFF5252)

    val LightBg = Color(0xFFF1F5FB)
    val LightSurface = Color(0xFFFFFFFF)
    val GlassLight = Color(0xCCFFFFFF)
    val GlassBorderLight = Color(0x4D3D5AFE)
}

private val DarkPalette = darkColorScheme(
    primary = StonicColors.NeonCyan,
    onPrimary = Color(0xFF001F26),
    secondary = StonicColors.ElectricViolet,
    onSecondary = Color.White,
    tertiary = StonicColors.CyberGreen,
    background = StonicColors.DeepSpace,
    onBackground = Color(0xFFEAF6FF),
    surface = StonicColors.SpaceSurface,
    onSurface = Color(0xFFEAF6FF),
    surfaceVariant = Color(0xFF17223D),
    onSurfaceVariant = Color(0xFF9DB2CE)
)

private val LightPalette = lightColorScheme(
    primary = Color(0xFF0077B6),
    onPrimary = Color.White,
    secondary = Color(0xFF5E35B1),
    onSecondary = Color.White,
    tertiary = Color(0xFF00897B),
    background = StonicColors.LightBg,
    onBackground = Color(0xFF0F172A),
    surface = StonicColors.LightSurface,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFE2E8F0),
    onSurfaceVariant = Color(0xFF475569)
)

@Composable
fun MasterStonicTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkPalette else LightPalette,
        content = content
    )
}
