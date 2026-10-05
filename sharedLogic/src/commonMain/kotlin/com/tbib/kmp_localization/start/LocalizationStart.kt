package com.tbib.kmp_localization.start

import com.tbib.kmp_localization.LocalizationManager
import com.tbib.kmp_localization.data_provider.EnglishProvider
import com.tbib.kmp_localization.data_provider.FrenchProvider

fun LocalizationManager.start() {
    registerProviders(
        EnglishProvider,
        FrenchProvider,
    )
    LocalizationManager.setDefaultLanguage("fr")
}
