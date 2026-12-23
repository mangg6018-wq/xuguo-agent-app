package me.rerere.rikkahub.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import me.rerere.rikkahub.ui.theme.presets.AutumnThemePreset
import me.rerere.rikkahub.ui.theme.presets.BlackThemePreset
import me.rerere.rikkahub.ui.theme.presets.ClaudeThemePreset
import me.rerere.rikkahub.ui.theme.presets.LiquidGlassThemePreset
import me.rerere.rikkahub.ui.theme.presets.MinimalThemePreset
import me.rerere.rikkahub.ui.theme.presets.OceanThemePreset
import me.rerere.rikkahub.ui.theme.presets.SakuraThemePreset
import me.rerere.rikkahub.ui.theme.presets.SpringThemePreset

data class PresetTheme(
    val id: String,
    val name: @Composable () -> Unit,
    val standardLight: ColorScheme,
    val standardDark: ColorScheme,
) {
    fun getColorScheme(dark: Boolean): ColorScheme {
        return if (dark) standardDark else standardLight
    }
}

val CijianSnowThemePreset = PresetTheme(
    id = "cijian_snow",
    name = { Text("❄️ 此间·初雪落肩(粉紫奶白)") },
    standardLight = lightColorScheme(
        primary = Color(0xFFD96B94),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFFFD9E6),
        onPrimaryContainer = Color(0xFF4A152B),
        secondary = Color(0xFF8B72BE),
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFEDE4FF),
        onSecondaryContainer = Color(0xFF2D1B4E),
        tertiary = Color(0xFF6A9AD9),
        tertiaryContainer = Color(0xFFDCEBFF),
        background = Color(0xFFFFF7FA),
        onBackground = Color(0xFF3D2833),
        surface = Color(0xFFFFF9FB),
        onSurface = Color(0xFF3D2833),
        surfaceVariant = Color(0xFFFCE8F0),
        onSurfaceVariant = Color(0xFF6E505E),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFFF2F7),
        surfaceContainer = Color(0xFFFDEBF2),
        surfaceContainerHigh = Color(0xFFF9E2EC),
        surfaceContainerHighest = Color(0xFFF4DAE6),
    ),
    standardDark = darkColorScheme(
        primary = Color(0xFFFFB0CD),
        primaryContainer = Color(0xFF6B2944),
        secondary = Color(0xFFD2BCFF),
        background = Color(0xFF1F161B),
        surface = Color(0xFF281C22),
    )
)

val KoisuruBerryThemePreset = PresetTheme(
    id = "koisuru_berry",
    name = { Text("🍓 Koisuru·粉嫩云朵团子") },
    standardLight = lightColorScheme(
        primary = Color(0xFFFF6B9D),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFFFD4E4),
        onPrimaryContainer = Color(0xFF4E0E26),
        secondary = Color(0xFFFF8FB8),
        secondaryContainer = Color(0xFFFFE5EF),
        tertiary = Color(0xFFB388FF),
        background = Color(0xFFFFF5F8),
        onBackground = Color(0xFF42202D),
        surface = Color(0xFFFFF8FA),
        onSurface = Color(0xFF42202D),
        surfaceVariant = Color(0xFFFFE0EC),
        onSurfaceVariant = Color(0xFF754658),
        surfaceContainerLow = Color(0xFFFFF0F5),
        surfaceContainer = Color(0xFFFFE8F0),
        surfaceContainerHigh = Color(0xFFFFDFEB),
        surfaceContainerHighest = Color(0xFFFFD6E5),
    ),
    standardDark = darkColorScheme(
        primary = Color(0xFFFFB2CC),
        background = Color(0xFF22141A),
        surface = Color(0xFF2B1921),
    )
)

val StarryDreamThemePreset = PresetTheme(
    id = "starry_dream",
    name = { Text("🌌 世纪星河·微醺紫雾") },
    standardLight = lightColorScheme(
        primary = Color(0xFF7E57C2),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFE8DDFF),
        onPrimaryContainer = Color(0xFF280D59),
        secondary = Color(0xFFD86C9B),
        secondaryContainer = Color(0xFFFFD9E8),
        background = Color(0xFFF9F6FF),
        onBackground = Color(0xFF2D2040),
        surface = Color(0xFFFCF9FF),
        onSurface = Color(0xFF2D2040),
        surfaceVariant = Color(0xFFEDE3FA),
        surfaceContainerLow = Color(0xFFF5F0FF),
        surfaceContainer = Color(0xFFEEE6FC),
        surfaceContainerHigh = Color(0xFFE7DCF9),
    ),
    standardDark = darkColorScheme(
        primary = Color(0xFFD0BCFF),
        background = Color(0xFF191424),
        surface = Color(0xFF221B30),
    )
)

val CreamMilkTeaThemePreset = PresetTheme(
    id = "cream_milktea",
    name = { Text("🧋 海盐奶盖·奶油杏粉") },
    standardLight = lightColorScheme(
        primary = Color(0xFFC87A65),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFFFDFD6),
        secondary = Color(0xFFD98A9C),
        secondaryContainer = Color(0xFFFFE3E9),
        background = Color(0xFFFFF9F5),
        onBackground = Color(0xFF402E29),
        surface = Color(0xFFFFFBF8),
        onSurface = Color(0xFF402E29),
        surfaceVariant = Color(0xFFF7E6DF),
        surfaceContainerLow = Color(0xFFFFF4EE),
        surfaceContainer = Color(0xFFFAECE4),
        surfaceContainerHigh = Color(0xFFF5E3D9),
    ),
    standardDark = darkColorScheme(
        primary = Color(0xFFFFB4A1),
        background = Color(0xFF211916),
        surface = Color(0xFF2B211D),
    )
)

val PresetThemes by lazy {
    listOf(
        CijianSnowThemePreset,
        KoisuruBerryThemePreset,
        LiquidGlassThemePreset,
        StarryDreamThemePreset,
        CreamMilkTeaThemePreset,
        SakuraThemePreset,
        OceanThemePreset,
        SpringThemePreset,
        AutumnThemePreset,
        BlackThemePreset,
        MinimalThemePreset,
        ClaudeThemePreset,
    )
}

fun findPresetTheme(id: String): PresetTheme {
    return PresetThemes.find { it.id == id } ?: CijianSnowThemePreset
}

fun findThemeById(id: String, customThemes: List<CustomTheme>): PresetTheme? {
    PresetThemes.find { it.id == id }?.let { return it }
    val custom = customThemes.find { it.id == id } ?: return null
    return PresetTheme(
        id = custom.id,
        name = { Text(custom.name) },
        standardLight = custom.generateColorScheme(dark = false),
        standardDark = custom.generateColorScheme(dark = true),
    )
}
