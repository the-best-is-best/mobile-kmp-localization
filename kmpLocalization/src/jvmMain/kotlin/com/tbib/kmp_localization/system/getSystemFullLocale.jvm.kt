package com.tbib.kmp_localization.system

import java.util.Locale

actual fun getSystemFullLocale(): String {
    // Returns the BCP 47 language tag (e.g., "en-US" or "ar-EG")
    return Locale.getDefault().toLanguageTag()
}
