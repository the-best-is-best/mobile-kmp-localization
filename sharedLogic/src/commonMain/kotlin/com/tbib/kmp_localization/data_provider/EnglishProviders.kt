package com.tbib.kmp_localization.data_provider

object EnglishProvider : AppLocalization {
    override val localeCode: String = "en"
    override fun hello(to: String): String = "Hello, $to!"
    override val welcome: String = "Welcome"
    override val logout: String = "Logout"
}
