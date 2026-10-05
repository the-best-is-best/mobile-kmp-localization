package com.tbib.kmp_localization

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.tbib.kmp_localization.start.start

fun main() = application {
    LocalizationManager.start()
    Window(
        onCloseRequest = ::exitApplication,
        title = "KMPLocalization",
    ) {
        App()
    }
}
