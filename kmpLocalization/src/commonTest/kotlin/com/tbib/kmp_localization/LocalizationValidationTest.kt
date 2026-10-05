package com.tbib.kmp_localization

import kotlin.test.Test
import kotlin.test.assertEquals

class LocalizationValidationTest {

    private class TestProvider(
        override val localeCode: String,
        val greeting: String
    ) : LocalizationProvider

    @Test
    fun testProviderRegistration() {
        val provider = TestProvider("en", "Hello")
        LocalizationManager.registerProviders(provider)
        LocalizationManager.changeLanguage("en")
        assertEquals("en", LocalizationManager.getCurrentLanguage())
    }
}
