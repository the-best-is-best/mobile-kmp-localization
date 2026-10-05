package com.tbib.kmp_localization

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tbib.kmp_localization.start.start
import kmplocalization.sharedui.generated.resources.Res
import kmplocalization.sharedui.generated.resources.compose_multiplatform
import org.jetbrains.compose.resources.painterResource

@Composable
fun App() {


    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        var currentLanguage by remember { mutableStateOf(LocalizationManager.getCurrentLanguage()) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = { showContent = !showContent }) {
                Text("Click me!")
            }
            AnimatedVisibility(showContent) {
                val greeting = remember(currentLanguage) { Greeting().greet() }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    Text("Compose: $greeting")

                    Spacer(Modifier.padding(10.dp))

                    ElevatedButton(
                        onClick = {
                            val nextLang = if (currentLanguage == "en") "fr" else "en"
                            LocalizationManager.changeLanguage(nextLang)
                            currentLanguage = LocalizationManager.getCurrentLanguage()
                        }
                    ) {
                        Text("current language is $currentLanguage")
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun AppPreview(){
    LocalizationManager.start()
    App()
}
