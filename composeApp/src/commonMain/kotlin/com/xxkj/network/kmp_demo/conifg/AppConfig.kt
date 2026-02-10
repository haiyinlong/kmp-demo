package com.xxkj.network.kmp_demo.conifg

data class AppConfig(
    val baseUrl: String,
    val isDebug: Boolean,
    val env: String,
)

expect object ConfigProvider {
    val config: AppConfig
}