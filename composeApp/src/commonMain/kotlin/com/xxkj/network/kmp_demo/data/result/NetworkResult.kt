package com.xxkj.network.kmp_demo.data.result

import com.xxkj.network.kmp_demo.utils.Logger
import io.ktor.client.call.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.utils.io.charsets.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * 封装网络接口返回的状态及结果
 */
sealed class NetworkResult<out T> {
    /**
     * 请求成功
     * @param data 响应数据
     */
    data class Success<T>(val data: T) : NetworkResult<T>()

    /**
     * 请求失败
     * @param exception 异常信息
     * @param message 错误消息
     */
    data class Error(
        val exception: Throwable,
        val message: String = exception.message ?: "Unknown error"
    ) : NetworkResult<Nothing>()

    /**
     * 加载中
     */
    data object Loading : NetworkResult<Nothing>()

    /**
     * 判断是否为成功状态
     */
    val isSuccess: Boolean
        get() = this is Success

    /**
     * 判断是否为错误状态
     */
    val isError: Boolean
        get() = this is Error

    /**
     * 判断是否为加载状态
     */
    val isLoading: Boolean
        get() = this is Loading


    /**
     * 当成功时执行操作
     * @param action 执行的操作
     */
    inline fun onSuccess(action: (T) -> Unit): NetworkResult<T> {
        if (this is Success) {
            action(data)
        }
        return this
    }

    /**
     * 当失败时执行操作
     * @param action 执行的操作
     */
    inline fun onError(action: (String) -> Unit): NetworkResult<T> {
        if (this is Error) {
            action(message)
        }
        return this
    }
}

suspend inline fun safeApiCall(
    crossinline apiCall: suspend () -> HttpResponse
): NetworkResult<ApiResult> {
    return try {
        val response = apiCall()
        when (response.status) {
            HttpStatusCode.OK -> {
                try {
                    val okResponse = response.body<ApiResult>()
                    NetworkResult.Success(okResponse)
                } catch (e: Exception) {
                    Logger.e("safeApiCall", "响应解释失败: ${e.message}", e)
                    NetworkResult.Error(e, "响应解释失败: ${e.message}")
                }
            }

            HttpStatusCode.Unauthorized -> {
                NetworkResult.Error(
                    Exception("Unauthorized"),
                    "认证失败，请重新登录"
                )
            }

            HttpStatusCode.Forbidden -> {
                NetworkResult.Error(
                    Exception("Forbidden"),
                    "权限不足"
                )
            }

            HttpStatusCode.NotFound -> {
                NetworkResult.Error(
                    Exception("Not Found"),
                    "请求的资源不存在"
                )
            }

            HttpStatusCode.InternalServerError -> {
                NetworkResult.Error(
                    Exception("Internal Server Error"),
                    "服务器内部错误"
                )
            }

            else -> {
                NetworkResult.Error(
                    Exception("HTTP ${response.status.value}"),
                    "请求失败: ${response.status.description}"
                )
            }
        }
    } catch (e: Exception) {
        Logger.e("safeApiCall", "请求失败: ${e.message}", e)
        NetworkResult.Error(e, "请求失败: ${e.message}")
    }
}


/**
 * 返回 Flow 的安全 API 调用函数
 * 适用于需要响应式编程的场景
 */
inline fun safeApiCallAsFlow(
    crossinline apiCall: suspend () -> HttpResponse
): Flow<NetworkResult<ApiResult>> = flow {
    emit(NetworkResult.Loading)  // 发送加载状态
    try {
        val response = apiCall()
        when (response.status) {
            HttpStatusCode.OK -> {
                try {
                    var bodyAsText = response.bodyAsText(Charsets.UTF_8)
                    Logger.i("safeApiCallAsFlow", "响应数据: $bodyAsText")
                    val okResponse = response.body<ApiResult>()
                    emit(NetworkResult.Success(okResponse))
                } catch (e: Exception) {
                    Logger.e(
                        "safeApiCallAsFlow",
                        "响应解释失败: ${e.message}",
                        e
                    )
                    emit(NetworkResult.Error(e, "响应解释失败: ${e.message}"))
                }
            }

            HttpStatusCode.Unauthorized -> {
                emit(
                    NetworkResult.Error(
                        Exception("Unauthorized"),
                        "认证失败，请重新登录"
                    )
                )
            }

            HttpStatusCode.Forbidden -> {
                emit(
                    NetworkResult.Error(
                        Exception("Forbidden"),
                        "权限不足"
                    )
                )
            }

            HttpStatusCode.NotFound -> {
                emit(
                    NetworkResult.Error(
                        Exception("Not Found"),
                        "请求的资源不存在"
                    )
                )
            }

            HttpStatusCode.InternalServerError -> {
                emit(
                    NetworkResult.Error(
                        Exception("Internal Server Error"),
                        "服务器内部错误"
                    )
                )
            }

            else -> {
                emit(
                    NetworkResult.Error(
                        Exception("HTTP ${response.status.value}"),
                        "请求失败: ${response.status.description}"
                    )
                )
            }
        }
    } catch (e: Exception) {
        Logger.e("safeApiCallAsFlow", "请求失败: ${e.message}", e)
        emit(NetworkResult.Error(e, "请求失败: ${e.message}"))
    }
}