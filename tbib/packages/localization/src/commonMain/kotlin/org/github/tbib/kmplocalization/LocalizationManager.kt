package org.github.tbib.kmplocalization

import org.github.tbib.kmplocalization.system.getSystemFullLocale

object LocalizationManager {
    private val supportedProviders = mutableMapOf<String, LocalizationProvider>()
    private var defaultLanguage: String? = null
    private var currentSelectedLanguage: String = getSystemFullLocale()
    private var currentProvider: LocalizationProvider? = null

    fun setDefaultLanguage(languageCode: String) {
        defaultLanguage = languageCode.lowercase().replace("_", "-")
        currentSelectedLanguage = defaultLanguage ?: supportedProviders.keys.first()
        updateCurrentProvider()
    }

    fun registerProviders(vararg providers: LocalizationProvider) {
        providers.forEach { provider ->
            val normalizedLang = provider.localeCode.lowercase().replace("_", "-")
            supportedProviders[normalizedLang] = provider
        }
        updateCurrentProvider()
    }

    fun changeLanguage(languageCode: String) {
        val normalizedLang = languageCode.lowercase().replace("_", "-")
        val baseLang = normalizedLang.substringBefore("-")

        val newLang = when {
            supportedProviders.containsKey(normalizedLang) -> normalizedLang
            supportedProviders.containsKey(baseLang) -> baseLang
            else -> defaultLanguage ?: supportedProviders.keys.first()
        }

        if (currentSelectedLanguage != newLang) {
            currentSelectedLanguage = newLang
            updateCurrentProvider()
        }
    }

    fun getCurrentLanguage(): String = currentSelectedLanguage

    fun isInitialized(): Boolean = supportedProviders.isNotEmpty()

    private fun updateCurrentProvider() {
        val baseLang = currentSelectedLanguage.substringBefore("-")
        currentProvider = supportedProviders[currentSelectedLanguage]
            ?: supportedProviders[baseLang]
                ?: supportedProviders[defaultLanguage]
                ?: supportedProviders.values.firstOrNull()
    }

    @Suppress("UNCHECKED_CAST")
    fun <T : LocalizationProvider> getProvider(): T {
        if (currentProvider == null) {
            updateCurrentProvider()
        }
        return (currentProvider as? T)
            ?: supportedProviders.values.firstOrNull() as? T
            ?: throw IllegalStateException("No localization providers registered or type mismatch!")
    }
}
