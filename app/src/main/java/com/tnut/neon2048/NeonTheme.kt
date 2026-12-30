package com.tnut.neon2048

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object NeonColors {
    val Background = Color(0xFF090A14)
    val SurfaceDark = Color(0xFF141628)
    val EmptyCell = Color(0xFF1C1F36)
    val CyanNeon = Color(0xFF00F0FF)
    val PinkNeon = Color(0xFFFF2A85)
    val PurpleNeon = Color(0xFFB026FF)
    val YellowNeon = Color(0xFFFFE600)
    val TextPrimary = Color(0xFFF5F7FF)
    val TextSecondary = Color(0xFF9BA3C7)
}

data class TileStyle(
    val backgroundColor: Color,
    val borderColor: Color,
    val textColor: Color
)

fun getTileStyle(value: Int): TileStyle {
    return when (value) {
        0 -> TileStyle(
            backgroundColor = NeonColors.EmptyCell,
            borderColor = Color(0xFF282C4A),
            textColor = Color.Transparent
        )
        2 -> TileStyle(
            backgroundColor = Color(0xFF0D2336),
            borderColor = Color(0xFF00F0FF),
            textColor = Color(0xFF00F0FF)
        )
        4 -> TileStyle(
            backgroundColor = Color(0xFF102A4C),
            borderColor = Color(0xFF2E8BFF),
            textColor = Color(0xFF70B5FF)
        )
        8 -> TileStyle(
            backgroundColor = Color(0xFF1B1F4F),
            borderColor = Color(0xFF5D5FEF),
            textColor = Color(0xFFB5B7FF)
        )
        16 -> TileStyle(
            backgroundColor = Color(0xFF2B144D),
            borderColor = Color(0xFFB026FF),
            textColor = Color(0xFFE0A3FF)
        )
        32 -> TileStyle(
            backgroundColor = Color(0xFF421145),
            borderColor = Color(0xFFFF2A85),
            textColor = Color(0xFFFF8EC0)
        )
        64 -> TileStyle(
            backgroundColor = Color(0xFF54102E),
            borderColor = Color(0xFFFF3864),
            textColor = Color(0xFFFF9DB3)
        )
        128 -> TileStyle(
            backgroundColor = Color(0xFF47370A),
            borderColor = Color(0xFFFFE600),
            textColor = Color(0xFFFFF380)
        )
        256 -> TileStyle(
            backgroundColor = Color(0xFF523209),
            borderColor = Color(0xFFFFB800),
            textColor = Color(0xFFFFD873)
        )
        512 -> TileStyle(
            backgroundColor = Color(0xFF5C2808),
            borderColor = Color(0xFFFF7A00),
            textColor = Color(0xFFFFB673)
        )
        1024 -> TileStyle(
            backgroundColor = Color(0xFF611C0A),
            borderColor = Color(0xFFFF4D00),
            textColor = Color(0xFFFFA07A)
        )
        2048 -> TileStyle(
            backgroundColor = Color(0xFF660F1D),
            borderColor = Color(0xFFFF003C),
            textColor = Color(0xFFFFFFFF)
        )
        else -> TileStyle(
            backgroundColor = Color(0xFF003B36),
            borderColor = Color(0xFF00FFAA),
            textColor = Color(0xFFFFFFFF)
        )
    }
}

private val NeonDarkColorScheme = darkColorScheme(
    primary = NeonColors.CyanNeon,
    secondary = NeonColors.PinkNeon,
    tertiary = NeonColors.PurpleNeon,
    background = NeonColors.Background,
    surface = NeonColors.SurfaceDark,
    onPrimary = Color(0xFF05070D),
    onSecondary = Color.White,
    onBackground = NeonColors.TextPrimary,
    onSurface = NeonColors.TextPrimary
)

@Composable
fun Neon2048Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NeonDarkColorScheme,
        content = content
    )
}
