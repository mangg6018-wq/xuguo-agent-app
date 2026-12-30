package me.rerere.rikkahub.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.LocalOverscrollFactory
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import kotlinx.serialization.Serializable
import me.rerere.rikkahub.ui.hooks.rememberAmoledDarkMode
import me.rerere.rikkahub.ui.hooks.rememberCurrentColorMode
import me.rerere.rikkahub.ui.hooks.rememberUserSettingsState

private val ExtendLightColors = lightExtendColors()
private val ExtendDarkColors = darkExtendColors()
val LocalExtendColors = compositionLocalOf { ExtendLightColors }

val LocalDarkMode = compositionLocalOf { false }

private val AMOLED_DARK_BACKGROUND = Color(0xFF000000)

@Serializable
enum class ColorMode {
    SYSTEM,
    LIGHT,
    DARK
}

@Composable
fun RikkahubTheme(
    colorMode: ColorMode = rememberCurrentColorMode(),
    content: @Composable () -> Unit
) {
    val settings by rememberUserSettingsState()

    val darkTheme = when (colorMode) {
        ColorMode.SYSTEM -> isSystemInDarkTheme()
        ColorMode.LIGHT -> false
        ColorMode.DARK -> true
    }
    val amoledDarkMode by rememberAmoledDarkMode()

    val colorScheme = when {
        false -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        else -> {
            val theme = findThemeById(settings.themeId, settings.customThemes)
                ?: findPresetTheme(settings.themeId)
            theme.getColorScheme(dark = darkTheme)
        }
    }
    val gWall by me.rerere.rikkahub.ui.pages.chat.XuguoWallpaperStore.wallpaperUriFlow.collectAsState()
    val aWall by me.rerere.rikkahub.ui.pages.chat.XuguoWallpaperStore.assistantWallpaperUriFlow.collectAsState()
    val wAlpha by me.rerere.rikkahub.ui.pages.chat.XuguoWallpaperStore.wallpaperAlphaFlow.collectAsState()
    val hasXuguoWall = !gWall.isNullOrBlank() || !aWall.isNullOrBlank()
    // 浓度 wAlpha 越高，上层卡片越通透（alpha 从 0.85 降到 0.35），设置页/侧边栏/二级页面同步变浓！
    val cardAlpha = (1.05f - wAlpha * 0.72f).coerceIn(0.32f, 0.86f)

    val colorSchemeConverted = remember(darkTheme, amoledDarkMode, colorScheme, hasXuguoWall, cardAlpha) {
        if (hasXuguoWall) {
            colorScheme.copy(
                background = Color.Transparent,
                surface = colorScheme.surface.copy(alpha = cardAlpha * 0.75f),
                surfaceContainerLowest = colorScheme.surfaceContainerLowest.copy(alpha = cardAlpha * 0.70f),
                surfaceContainerLow = colorScheme.surfaceContainerLow.copy(alpha = cardAlpha * 0.80f),
                surfaceContainer = colorScheme.surfaceContainer.copy(alpha = cardAlpha),
                surfaceContainerHigh = colorScheme.surfaceContainerHigh.copy(alpha = (cardAlpha + 0.06f).coerceAtMost(0.90f)),
                surfaceContainerHighest = colorScheme.surfaceContainerHighest.copy(alpha = (cardAlpha + 0.10f).coerceAtMost(0.92f)),
                surfaceVariant = colorScheme.surfaceVariant.copy(alpha = cardAlpha)
            )
        } else if (darkTheme && amoledDarkMode) {
            colorScheme.copy(
                background = AMOLED_DARK_BACKGROUND,
                surface = AMOLED_DARK_BACKGROUND,
            )
        } else {
            colorScheme
        }
    }
    val extendColors = if (darkTheme) ExtendDarkColors else ExtendLightColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        DisposableEffect(view, darkTheme) {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            val previousLightStatusBars = controller.isAppearanceLightStatusBars
            val previousLightNavigationBars = controller.isAppearanceLightNavigationBars
            controller.apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
            onDispose {
                controller.isAppearanceLightStatusBars = previousLightStatusBars
                controller.isAppearanceLightNavigationBars = previousLightNavigationBars
            }
        }
    }

    val typography = rememberAppTypography(settings.displaySetting)
    val (appDensity, baseFontScale) = rememberAppDensity(settings.displaySetting)

    CompositionLocalProvider(
        LocalDarkMode provides darkTheme,
        LocalExtendColors provides extendColors,
        LocalOverscrollFactory provides null,
        LocalDensity provides appDensity,
        LocalBaseFontScale provides baseFontScale,
    ) {
        MaterialExpressiveTheme(
            colorScheme = colorSchemeConverted,
            typography = typography,
            content = content,
            motionScheme = MotionScheme.expressive()
        )
    }
}

val MaterialTheme.extendColors
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendColors.current
