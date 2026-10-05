package com.tbib.kmp_localization.system

import java.util.Locale

actual fun getSystemFullLocale(): String {
    val locale = Locale.getDefault()
    val country = locale.country
    val language = locale.language
    return if (country.isNotEmpty()) "$language-$country" else language
}
