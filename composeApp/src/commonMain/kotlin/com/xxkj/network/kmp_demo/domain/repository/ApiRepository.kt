package com.xxkj.network.kmp_demo.domain.repository

import com.xxkj.network.kmp_demo.data.ApiTestRequest
import com.xxkj.network.kmp_demo.data.result.ApiResult
import com.xxkj.network.kmp_demo.data.result.NetworkResult
import kotlinx.coroutines.flow.Flow

interface ApiRepository {
    fun execute(request: ApiTestRequest): Flow<NetworkResult<ApiResult>>
}