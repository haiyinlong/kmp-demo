package com.xxkj.network.kmp_demo.data.di

import com.xxkj.network.kmp_demo.data.config.ApiClient
import com.xxkj.network.kmp_demo.data.repository.ApiRepositoryImpl
import com.xxkj.network.kmp_demo.domain.repository.ApiRepository
import io.ktor.client.*
import org.koin.dsl.module

val dataModule = module {
    single<HttpClient> { ApiClient().client }
    single<ApiRepository> { ApiRepositoryImpl(get()) }
}