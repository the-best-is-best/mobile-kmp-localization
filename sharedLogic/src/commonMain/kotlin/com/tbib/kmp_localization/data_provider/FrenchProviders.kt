package com.tbib.kmp_localization.data_provider

object FrenchProvider : AppLocalization {
    override val localeCode: String = "fr"
    override fun hello(to: String): String = "Bonjour, $to!"
    override val welcome: String = "Bienvenue"
    override val logout: String = "Se déconnecter"
}
