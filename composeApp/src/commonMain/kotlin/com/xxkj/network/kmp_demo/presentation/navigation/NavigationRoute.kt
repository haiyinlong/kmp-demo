package com.xxkj.network.kmp_demo.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.ui.graphics.vector.ImageVector

enum class NavigationRoute(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    HOME("home", "首页", Icons.Default.Home),
    REQUEST(
        "request",
        "API 请求测试",
        Icons.Default.RequestQuote
    )
}
