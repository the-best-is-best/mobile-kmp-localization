package com.tbib.kmp_localization.data_provider

import com.tbib.kmp_localization.LocalizationManager
import com.tbib.kmp_localization.LocalizationProvider

interface AppLocalization : LocalizationProvider {
    fun hello(to: String): String
    val welcome: String
    val logout: String
}

val LocalizationManager.Strings: AppLocalization
    get() = LocalizationManager.getProvider()
