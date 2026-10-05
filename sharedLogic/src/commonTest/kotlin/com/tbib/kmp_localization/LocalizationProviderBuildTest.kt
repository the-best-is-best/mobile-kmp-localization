package com.tbib.kmp_localization

import com.tbib.kmp_localization.data_provider.EnglishProvider
import com.tbib.kmp_localization.data_provider.FrenchProvider
import kotlin.test.Test
import kotlin.test.assertEquals

class LocalizationProviderBuildTest {

    @Test
    fun testLocalizationProviders() {
        LocalizationManager.registerProviders(EnglishProvider, FrenchProvider)
        LocalizationManager.setDefaultLanguage("en")
        assertEquals("Hello, World!", EnglishProvider.hello("World"))
        assertEquals("Bonjour, World!", FrenchProvider.hello("World"))
    }
}
