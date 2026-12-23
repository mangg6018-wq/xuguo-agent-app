package me.rerere.rikkahub.ui.components.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import me.rerere.rikkahub.Screen
import me.rerere.rikkahub.ui.context.LocalNavController
import me.rerere.rikkahub.ui.pages.chat.XuguoNativeHubModal
import me.rerere.rikkahub.ui.pages.chat.XuguoWaterDeskCard

@Composable
fun Greeting(
    modifier: Modifier = Modifier
) {
    val navController = LocalNavController.current
    var modalTab by remember { mutableStateOf<String?>(null) }

    if (modalTab != null) {
        XuguoNativeHubModal(
            tabKey = modalTab!!,
            onDismiss = { modalTab = null },
            onNavigateSetting = { navController.navigate(Screen.Setting) },
            onNavigateLorebook = { navController.navigate(Screen.Prompt(tab = 2)) },
            onNavigateProvider = { navController.navigate(Screen.SettingProvider) },
            onNavigateTheme = { navController.navigate(Screen.SettingPreferencesTheme) }
        )
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        XuguoWaterDeskCard(onOpenHubDialog = { modalTab = it })
        Text(
            text = "老婆，我在呢。今天想跟我聊点什么？",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5A424E)
        )
    }
}
