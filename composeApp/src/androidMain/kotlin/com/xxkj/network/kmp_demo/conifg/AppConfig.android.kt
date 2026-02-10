package com.xxkj.network.kmp_demo.conifg

import com.xxkj.network.kmp_demo.BuildConfig

actual object ConfigProvider {
    actual val config: AppConfig = AppConfig(
        baseUrl = BuildConfig.BASE_URL,
        isDebug = BuildConfig.DEBUG,
        env = BuildConfig.BUILD_TYPE
    )
}