package com.xxkj.network.kmp_demo.conifg.theme


import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

class ThemeManager {
    private val _isDarkTheme: MutableState<Boolean> = mutableStateOf(true)
    val isDarkTheme: MutableState<Boolean> = _isDarkTheme

    fun toggleTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

    fun getCurrentColorScheme(): ColorScheme {
        return if (_isDarkTheme.value) AppTheme.DarkColors else AppTheme.LightColors
    }
}