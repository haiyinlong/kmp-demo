package com.xxkj.network.kmp_demo.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xxkj.network.kmp_demo.data.ApiTestRequest
import com.xxkj.network.kmp_demo.data.result.NetworkResult
import com.xxkj.network.kmp_demo.domain.repository.ApiRepository
import com.xxkj.network.kmp_demo.utils.Logger
import kotlinx.coroutines.flow.*

class ApiRequestViewModel(
    private val apiRepository: ApiRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(ApiRequestUiState())
    val uiState: StateFlow<ApiRequestUiState> = _uiState.asStateFlow()

    fun changeExpanded() {
        _uiState.value = _uiState.value.copy(
            isExpanded = !_uiState.value.isExpanded
        )
    }

    fun changeExpanded(value: Boolean) {
        _uiState.value = _uiState.value.copy(
            isExpanded = value
        )
    }

    fun changeSelectedMethod(value: String) {
        _uiState.value = _uiState.value.copy(
            selectedMethod = value
        )
    }

    fun changeRequestUrl(value: String) {
        _uiState.value = _uiState.value.copy(
            requestUrl = value
        )
    }

    fun changeRequestParams(value: String) {
        _uiState.value = _uiState.value.copy(
            requestParams = value
        )
    }

    fun invokeApi() {

        var apiRequest = ApiTestRequest(_uiState.value.requestUrl)
        _uiState.value = _uiState.value.copy(
            isLoading = true,
            error = null,
            responseText = "正在发送请求到: $_uiState.value.responseText"
        )
        // 组装请求
        apiRepository.execute(apiRequest)
            .onEach { result ->
                when (result) {
                    is NetworkResult.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                            error = null,
                        )
                    }

                    is NetworkResult.Success -> {
                        Logger.i(
                            "ApiRequestViewModel",
                            "invokeApi: ${result.data}"
                        )
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = null,
                            responseText = result.data.toString()
                        )
                    }

                    is NetworkResult.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = result.message,
                            responseText = ""
                        )
                    }

                }
            }.catch { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message,
                    responseText = ""
                )
            }.launchIn(viewModelScope)
    }
}


/**
 * 每个界面都需要一个对应的 UI 状态类用来管理界面状态<br>
 * 界面状态类应该尽量精简，只包含界面需要的状态数据<br>
 * 界面状态类应该尽量避免包含业务逻辑<br>
 *
 */
data class ApiRequestUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedMethod: String = "GET",
    val requestParams: String = "",
    val requestUrl: String = "",
    val responseText: String = "",
    val isExpanded: Boolean = false,
)