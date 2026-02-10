package com.xxkj.network.kmp_demo.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.xxkj.network.kmp_demo.conifg.ConfigProvider
import com.xxkj.network.kmp_demo.conifg.theme.ThemeManager
import com.xxkj.network.kmp_demo.presentation.navigation.NavigationRoute
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val themeManager = koinInject<ThemeManager>()
    val config = remember { ConfigProvider.config }
    CommonScreenWrapper(title = NavigationRoute.HOME.title) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Hello Word!")
            Text("${config.isDebug}")
            Text("${config.baseUrl}")
            Text("${config.env}")

            Button(
                onClick = { themeManager.toggleTheme() },
            ) {
                Text(
                    text = if (themeManager.isDarkTheme.value) "切换到浅色主题" else "切换到深色主题"
                )
            }

        }
    }
}
