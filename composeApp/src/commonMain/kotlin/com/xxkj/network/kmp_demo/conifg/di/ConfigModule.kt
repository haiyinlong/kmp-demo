package com.xxkj.network.kmp_demo.conifg.di

import com.xxkj.network.kmp_demo.conifg.theme.ThemeManager
import org.koin.dsl.module

val configModule = module {
    single<ThemeManager> { ThemeManager() }
}