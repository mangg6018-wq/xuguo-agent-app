package me.rerere.rikkahub.ui.pages.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import me.rerere.rikkahub.data.datastore.Settings
import me.rerere.rikkahub.data.datastore.getCurrentAssistant
import me.rerere.rikkahub.ui.theme.LocalDarkMode

@Composable
fun AssistantBackground(setting: Settings, modifier: Modifier) {
    val globalWall by XuguoWallpaperStore.wallpaperUriFlow.collectAsState()
    val assistantWall by XuguoWallpaperStore.assistantWallpaperUriFlow.collectAsState()
    if (!globalWall.isNullOrBlank() || !assistantWall.isNullOrBlank()) {
        // 已经选了 Xuguo 全局或助手壁纸，直接透明让底层 XuguoGlobalWallpaperLayer 透出来！
        Box(modifier = modifier.fillMaxSize())
        return
    }
    val assistant = setting.getCurrentAssistant()
    if (assistant.useGradientBackground) {
        MeshGradientBackground(modifier = modifier)
        return
    }
    val bg = effectiveBackground(
        darkTheme = LocalDarkMode.current,
        background = assistant.background,
        darkBackground = assistant.darkBackground,
        lightBackground = assistant.lightBackground,
        mode = assistant.backgroundMode,
    )
    if (bg != null) {
        val backgroundColor = MaterialTheme.colorScheme.background
        val backgroundOpacity = assistant.backgroundOpacity.coerceIn(0f, 1f)
        val scrim = wallpaperScrim(LocalDarkMode.current)
        Box(modifier = modifier) {
            AsyncImage(
                model = bg,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .alpha(backgroundOpacity)
            )

            if (scrim.topAlpha > 0f || scrim.bottomAlpha > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    backgroundColor.copy(alpha = scrim.topAlpha),
                                    backgroundColor.copy(alpha = scrim.bottomAlpha),
                                )
                            )
                        )
                )
            }
        }
    }
}
