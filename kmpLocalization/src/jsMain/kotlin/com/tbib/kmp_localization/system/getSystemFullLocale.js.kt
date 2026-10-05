package com.tbib.kmp_localization.system

actual fun getSystemFullLocale(): String {
    return js("navigator.language || navigator.userLanguage") as String
}
