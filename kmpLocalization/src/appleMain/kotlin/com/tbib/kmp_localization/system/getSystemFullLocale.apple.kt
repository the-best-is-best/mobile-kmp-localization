package com.tbib.kmp_localization.system

import platform.Foundation.NSLocale
import platform.Foundation.countryCode
import platform.Foundation.currentLocale
import platform.Foundation.languageCode
import platform.Foundation.preferredLanguages


actual fun getSystemFullLocale(): String {
    val currentLocale = NSLocale.currentLocale
    val language = currentLocale.languageCode
    val country = currentLocale.countryCode

    if (language.isNotEmpty()) {
        return if (!country.isNullOrEmpty()) {
            "$language-$country"
        } else {
            language
        }
    }

    val preferred = NSLocale.preferredLanguages.firstOrNull() as? String
    if (!preferred.isNullOrEmpty()) {
        return preferred.replace("_", "-")
    }

    return "en"
}
