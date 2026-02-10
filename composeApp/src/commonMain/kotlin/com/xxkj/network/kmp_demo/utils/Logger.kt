package com.xxkj.network.kmp_demo.utils

object Logger {
    /**
     * 日志级别枚举
     */
    enum class Level {
        DEBUG,
        INFO,
        WARN,
        ERROR
    }

    fun d(tag: String, message: String, throwable: Throwable? = null) {
        log(Level.DEBUG, tag, message, throwable)
    }

    fun i(tag: String, message: String, throwable: Throwable? = null) {
        log(Level.INFO, tag, message, throwable)
    }

    fun w(tag: String, message: String, throwable: Throwable? = null) {
        log(Level.WARN, tag, message, throwable)
    }

    fun e(tag: String, message: String, throwable: Throwable? = null) {
        log(Level.ERROR, tag, message, throwable)
    }

}

/**
 * 平台特定的日志实现
 * @param level 日志级别
 * @param tag 标签
 * @param message 消息
 * @param throwable 异常（可选）
 */
expect fun log(
    level: Logger.Level,
    tag: String,
    message: String,
    throwable: Throwable? = null
)
