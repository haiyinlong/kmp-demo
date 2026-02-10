@file:OptIn(ExperimentalMaterial3Api::class)

package com.xxkj.network.kmp_demo.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.xxkj.network.kmp_demo.presentation.navigation.NavigationRoute
import com.xxkj.network.kmp_demo.presentation.viewmodel.ApiRequestViewModel
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApiRequestScreen() {
    val viewModel: ApiRequestViewModel = koinInject()
    val uiState by viewModel.uiState.collectAsState()

    // 根据请求地址判断按钮是否可用
    val isButtonEnabled = remember(uiState.requestUrl) {
        uiState.requestUrl.isNotBlank() && uiState.requestUrl.trim().length > 2
    }
    val httpMethods =
        remember { listOf("GET", "POST", "PUT", "DELETE", "PATCH") }

    CommonScreenWrapper(title = NavigationRoute.REQUEST.title) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 请求方式下拉框
            ExposedDropdownMenuBox(
                expanded = uiState.isExpanded,
                onExpandedChange = { viewModel.changeExpanded() }
            ) {
                OutlinedTextField(
                    modifier = Modifier.menuAnchor(
                        ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                        true
                    ).fillMaxWidth(),
                    value = uiState.selectedMethod,
                    onValueChange = { viewModel.changeSelectedMethod(it) },
                    label = { Text("请求方式") },
                    readOnly = true,
                    trailingIcon = {
                        Icon(
                            imageVector = if (uiState.isExpanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                            contentDescription = null
                        )
                    },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                )

                ExposedDropdownMenu(
                    expanded = uiState.isExpanded,
                    onDismissRequest = { viewModel.changeExpanded(false) }
                ) {
                    httpMethods.forEach { method ->
                        DropdownMenuItem(
                            text = { Text(method) },
                            onClick = {
                                viewModel.changeSelectedMethod(method)
                                viewModel.changeExpanded(false)
                            },
                            contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                        )
                    }
                }
            }

            // 请求地址
            OutlinedTextField(
                value = uiState.requestUrl,
                onValueChange = { viewModel.changeRequestUrl(it) },
                label = { Text("请求地址") },
                placeholder = { Text("请输入请求地址，例如：https://api.example.com/data") },
                modifier = Modifier.fillMaxWidth()
            )

            // 请求参数设置
            OutlinedTextField(
                value = uiState.requestParams,
                onValueChange = { viewModel.changeRequestParams(it) },
                label = { Text("请求参数") },
                placeholder = { Text("请输入请求参数(JSON格式)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                maxLines = 6
            )

            // 发送按钮
            Button(
                onClick = {
                    viewModel.invokeApi()
                },
                enabled = isButtonEnabled,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("发送请求")
            }

            // 响应结果显示
            if (uiState.responseText.isNotEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "响应结果:",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = uiState.responseText,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}
