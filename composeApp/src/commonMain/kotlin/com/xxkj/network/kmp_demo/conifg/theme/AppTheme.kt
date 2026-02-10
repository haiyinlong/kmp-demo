package com.xxkj.network.kmp_demo.conifg.theme

import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


object AppTheme {
    private val Primary = Color(0xFF6200EE)
    private val Secondary = Color(0xFF03DAC6)
    private val Background = Color(0xFFFFFBFE)
    private val OnPrimary = Color(0xFFFFFFFF)  // 用于在 primary 背景上的文本
    private val OnSecondary = Color(0xFFFFFFFF) // 用于在 secondary 背景上的文本
    private val OnBackground = Color(0xFF000000) // 用于在 background 背景上的文本

    val LightColors = lightColorScheme(
        primary = Primary,
        secondary = Secondary,
        background = Background,
        onPrimary = OnPrimary,
        onSecondary = OnSecondary,
        onBackground = OnBackground
    )

    val DarkColors = darkColorScheme(
        primary = Primary.copy(alpha = 0.8f),
        secondary = Secondary.copy(alpha = 0.8f),
        background = Color.Black,
        onPrimary = OnPrimary,      // 确保在 primary 颜色背景上有高对比度的文本
        onSecondary = OnSecondary,  // 确保在 secondary 颜色背景上有高对比度的文本
        onBackground = Color.White  // 在深色背景下使用白色文本
    )

    // 自定义字体
    val Typography = Typography(
        headlineLarge = TextStyle(
            fontSize = 32.sp,
            lineHeight = 40.sp,
            fontWeight = FontWeight.Bold
        ),
        bodyLarge = TextStyle(
            fontSize = 16.sp,
            lineHeight = 24.sp
        )
    )
}
