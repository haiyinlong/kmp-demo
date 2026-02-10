package com.xxkj.network.kmp_demo.data.config

import com.xxkj.network.kmp_demo.conifg.ConfigProvider
import io.ktor.client.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

class ApiClient {

    val client = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
                prettyPrint = true
            })
        }
        // 日志配置
        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.INFO
        }
        // 安装超时插件
        install(HttpTimeout) {
            requestTimeoutMillis = 20_000L
            connectTimeoutMillis = 20_000L
            socketTimeoutMillis = 20_000L
        }
        // 安装默认请求插件
        install(DefaultRequest) {
            // 设置默认请求头
            header("Content-Type", "application/json")
            header("Accept", "*/*")
            header("User-Agent", "KMP-App/1.0")

            // 设置基础URL
            url(ConfigProvider.config.baseUrl)
        }

        // 安装HTTP重定向插件
        install(HttpRedirect) {
            checkHttpMethod = false
            allowHttpsDowngrade = false
        }
    }
}