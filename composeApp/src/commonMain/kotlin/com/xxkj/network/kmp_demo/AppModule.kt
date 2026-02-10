package com.xxkj.network.kmp_demo

import com.xxkj.network.kmp_demo.conifg.di.configModule
import com.xxkj.network.kmp_demo.data.di.dataModule
import com.xxkj.network.kmp_demo.presentation.di.viewModelModule
import org.koin.dsl.module

val appModule = module {
    includes(configModule)
    includes(dataModule)
    includes(viewModelModule)
}