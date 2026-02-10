package com.xxkj.network.kmp_demo.data.repository

import com.xxkj.network.kmp_demo.data.ApiTestRequest
import com.xxkj.network.kmp_demo.data.result.ApiResult
import com.xxkj.network.kmp_demo.data.result.NetworkResult
import com.xxkj.network.kmp_demo.data.result.safeApiCallAsFlow
import com.xxkj.network.kmp_demo.domain.repository.ApiRepository
import io.ktor.client.*
import io.ktor.client.request.*
import kotlinx.coroutines.flow.Flow

class ApiRepositoryImpl(private val client: HttpClient) : ApiRepository {
    override fun execute(request: ApiTestRequest): Flow<NetworkResult<ApiResult>> =
        safeApiCallAsFlow {
            client.get(request.url)
        }
}
