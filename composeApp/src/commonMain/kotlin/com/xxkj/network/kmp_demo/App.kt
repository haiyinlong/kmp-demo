package com.xxkj.network.kmp_demo

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.xxkj.network.kmp_demo.conifg.theme.AppTheme
import com.xxkj.network.kmp_demo.conifg.theme.ThemeManager
import com.xxkj.network.kmp_demo.presentation.navigation.BottomNavigationBar
import com.xxkj.network.kmp_demo.presentation.navigation.NavigationRoute
import com.xxkj.network.kmp_demo.presentation.screen.ApiRequestScreen
import com.xxkj.network.kmp_demo.presentation.screen.HomeScreen
import org.koin.compose.KoinApplication
import org.koin.compose.koinInject

@Composable
@Preview
fun App() {
    KoinApplication(
        application = {
            modules(appModule)
        }
    ) {
        val themeManager = koinInject<ThemeManager>()
        val isDarkTheme by themeManager.isDarkTheme

        MaterialTheme(
            colorScheme = if (isDarkTheme) AppTheme.DarkColors else AppTheme.LightColors,
            typography = AppTheme.Typography
        ) {
            val navController = rememberNavController()
            Scaffold(bottomBar = { BottomNavigationBar(navController) }) { paddingValues ->
                NavHost(
                    navController = navController,
                    startDestination = NavigationRoute.HOME.route,
                    modifier = Modifier.padding(bottom = paddingValues.calculateBottomPadding())
                ) {
                    composable(NavigationRoute.HOME.route) {
                        HomeScreen()
                    }
                    composable(NavigationRoute.REQUEST.route) {
                        ApiRequestScreen()
                    }
                }
            }
        }
    }
}
