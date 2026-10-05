@file:OptIn(ExperimentalJsExport::class)

package com.tbib.kmp_localization

import com.tbib.kmp_localization.start.start
import kotlin.js.ExperimentalJsExport
import kotlin.js.JsExport

@JsExport
fun getCurrentLanguage(): String {
    LocalizationManager.start()
    return LocalizationManager.getCurrentLanguage()
}

@JsExport
fun changeLanguage(languageCode: String) {
    LocalizationManager.start()
    LocalizationManager.changeLanguage(languageCode)
}
