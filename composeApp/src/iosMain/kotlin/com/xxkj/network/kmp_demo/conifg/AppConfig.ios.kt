package com.xxkj.network.kmp_demo.conifg

import platform.Foundation.NSBundle

actual object ConfigProvider {
    actual val config: AppConfig = run {
        val env =
            NSBundle.mainBundle.objectForInfoDictionaryKey("ENVIRONMENT") as? String
        when (env) {
            "DEV" -> AppConfig(
                baseUrl = "https://dev.api.example.com",
                isDebug = true,
                env = "DEV"
            )

            "STAGING" -> AppConfig(
                baseUrl = "https://staging.api.example.com",
                isDebug = false,
                env = "STAGING"
            )

            else -> AppConfig( // PROD
                baseUrl = "https://api.example.com",
                isDebug = false,
                env = "PROD"
            )
        }
    }
}