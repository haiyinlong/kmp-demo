package com.xxkj.network.kmp_demo.data.result

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.serializer


@Serializable
data class ApiResult(
    /**
     * 响应状态码
     */
    val code: Int,

    /**
     * 响应消息
     */
    val msg: String,

    /**
     * 响应数据，可以是任意JSON结构
     */
    val data: JsonElement? = null
)

fun ApiResult.isSuccess(): Boolean {
    return code == 200
}

fun ApiResult.isError(): Boolean {
    return !isSuccess()
}

fun ApiResult.getData(): JsonElement? {
    return data
}

fun ApiResult.getMsg(): String {
    return msg
}

// 专门针对 JsonElement 类型的扩展函数，用于解析成其他类型
inline fun <reified T> ApiResult.parseData(): T? {
    return try {
        if (data == null) return null
        val json = Json {
            isLenient = true
            ignoreUnknownKeys = true
            allowStructuredMapKeys = true
        }
        json.decodeFromJsonElement<T>(serializer(), data)
    } catch (e: Exception) {
        null
    }
}

inline fun <reified T> ApiResult.parseDataOrThrow(): T {
    if (data == null) throw IllegalStateException("Data is null")
    val json = Json {
        isLenient = true
        ignoreUnknownKeys = true
        allowStructuredMapKeys = true
    }
    return json.decodeFromJsonElement<T>(serializer(), data)
}
