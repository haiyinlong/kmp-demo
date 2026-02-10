package com.xxkj.network.kmp_demo.presentation.di

import com.xxkj.network.kmp_demo.presentation.viewmodel.ApiRequestViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { ApiRequestViewModel(get()) }
}
