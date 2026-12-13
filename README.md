> [TBIB Kotlin 2.5 JVM modules and MIT license](tbib/README.md)

# KMPLocalization 🌍

**KMPLocalization** is a high-performance, type-safe **Kotlin Multiplatform (KMP)** localization and
internationalization (i18n) library engineered with **Compile-Time Safety** for **Android, iOS,
Desktop (JVM), and Web (JS/Wasm)**.

---

## ✨ Features

- 🔒 **Compile-Time Safety**: Translation keys are defined via Kotlin interfaces (`AppLocalization`).
  Adding a new key forces implementation across all language providers at compile time—no runtime
  validation tests required.
- 🚀 **Zero-Overhead Direct Access**: Direct method and property calls
  (`LocalizationManager.Strings.hello(...)`) with zero map lookups or reflection overhead.
- 🌍 **Kotlin Multiplatform Support**: Fully supports `commonMain`, Android (`androidMain`), iOS
  (`appleMain`/`iosMain`), Desktop (`jvmMain`), and Web (`jsMain`).
- 📱 **Automatic System Locale Detection**: Automatically detects the host device's system language
  out-of-the-box across all target platforms.
- 🔄 **Dynamic Language Switching**: Switch languages at runtime instantly with automatic fallback to
  base language and default language.

---

## 📦 1. Adding the Dependency

To use `kmpLocalization` in your Kotlin Multiplatform project, add it to your module's
`build.gradle.kts` (e.g., in `sharedLogic`):

```kotlin
kotlin {
  sourceSets {
    commonMain.dependencies {
      implementation(project(":kmpLocalization"))
    }
  }
}
```

If you are building an iOS framework from your shared module, export `kmpLocalization` so its APIs are exposed to Swift:

```kotlin
kotlin {
  listOf(
    iosArm64(),
    iosSimulatorArm64()
  ).forEach { iosTarget ->
    iosTarget.binaries.framework {
      baseName = "SharedLogic"
      isStatic = true
      export(project(":kmpLocalization"))
    }
  }
}
```

---

## 🏗️ 2. Architecture & Core Components

- **[`LocalizationManager`](kmpLocalization/src/commonMain/kotlin/com/tbib/kmp_localization/LocalizationManager.kt)**:
  The central singleton object managing providers, system locale detection, active language, and
  type-safe string retrieval.
- **[`LocalizationProvider`](kmpLocalization/src/commonMain/kotlin/com/tbib/kmp_localization/LocalizationProvider.kt)**:
  The base interface defining locale codes.

---

## 🚀 3. Step-by-Step Usage Guide

### Step A: Define AppLocalization Interface

Create a shared localization interface defining all your translation methods and properties. If you
add a new property or method here, the Kotlin compiler will immediately require it in all providers:

```kotlin
package com.tbib.kmp_localization.data_provider

import com.tbib.kmp_localization.LocalizationManager
import com.tbib.kmp_localization.LocalizationProvider

interface AppLocalization : LocalizationProvider {
    fun hello(to: String): String
    val welcome: String
    val logout: String
}

val LocalizationManager.Strings: AppLocalization
    get() = LocalizationManager.getProvider()
```

### Step B: Implement Localization Providers

Create provider objects for each supported language implementing `AppLocalization`:

```kotlin
object EnglishProvider : AppLocalization {
    override val localeCode: String = "en"
    override fun hello(to: String): String = "Hello, $to!"
    override val welcome: String = "Welcome"
    override val logout: String = "Logout"
}

object FrenchProvider : AppLocalization {
    override val localeCode: String = "fr"
    override fun hello(to: String): String = "Bonjour, $to!"
    override val welcome: String = "Bienvenue"
    override val logout: String = "Se déconnecter"
}
```

### Step C: Initialize Localization Manager

Register your providers on app startup (e.g., using an extension function):

```kotlin
import com.tbib.kmp_localization.LocalizationManager
import com.tbib.kmp_localization.data_provider.EnglishProvider
import com.tbib.kmp_localization.data_provider.FrenchProvider

fun LocalizationManager.start() {
    registerProviders(
        EnglishProvider,
        FrenchProvider,
    )
}
```

---

## 🎯 4. Platform-Specific Setup & Target Integration

To ensure `LocalizationManager` works correctly across all targets, follow the target-specific
initialization guidelines below:

### 📱 Android (`androidMain`)

Initialize `LocalizationManager` inside your custom `Application` class or `MainActivity.onCreate()`:

```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate()
        LocalizationManager.start()
        setContent {
            App()
        }
    }
}
```

* **System Locale Handling**: Automatically detects locale via `java.util.Locale.getDefault().toLanguageTag()` (e.g. `en-US`, `fr-FR`).

### 🍏 iOS (`appleMain` / `iosMain`)

In Swift, Kotlin singletons (`object`) are exposed as static instances using `.shared` (e.g., `LocalizationManager.shared`).

Initialize localization in your `App` initializer:

```swift
import SwiftUI
import SharedLogic

@main
struct iOSApp: App {
    init() {
        LocalizationManager.shared.start()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
```

Usage in SwiftUI views:

```swift
import SwiftUI
import SharedLogic

struct ContentView: View {
    @State private var currentLanguage = LocalizationManager.shared.getCurrentLanguage()

    var body: some Scene {
        VStack(spacing: 16) {
            Text(LocalizationManager.shared.Strings.hello(to: "SwiftUI"))

            Button("Current language is \(currentLanguage)") {
                let baseLang = String(currentLanguage.prefix(2)).lowercased()
                let nextLang = baseLang == "en" ? "fr" : "en"
                LocalizationManager.shared.changeLanguage(languageCode: nextLang)
                currentLanguage = LocalizationManager.shared.getCurrentLanguage()
            }
            .buttonStyle(.borderedProminent)
        }
    }
}
```

* **System Locale Handling**: Automatically detects locale via `NSLocale.preferredLanguages.first`.

### 💻 Desktop / JVM (`jvmMain`)

Initialize localization at the entry point of your Desktop application in `main.kt`:

```kotlin
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.tbib.kmp_localization.LocalizationManager
import com.tbib.kmp_localization.start.start

fun main() = application {
    LocalizationManager.start()

    Window(
        onCloseRequest = ::exitApplication,
        title = "KMPLocalization"
    ) {
        App()
    }
}
```

* **System Locale Handling**: Automatically detects locale via Java's `Locale.getDefault()`.

### 🌐 Web / JS (`jsMain`)

Initialize localization when your web application bootstraps:

```kotlin
fun main() {
    LocalizationManager.start()
}
```

* **System Locale Handling**: Automatically detects locale via `window.navigator.language`.

---

## 💡 5. Fetching Strings & Dynamic Language Switching

### Kotlin (`commonMain` / Android / Desktop / Web)

```kotlin
// Type-safe string retrieval using extension property LocalizationManager.Strings
val greeting = LocalizationManager.Strings.hello("Alice")
val welcomeText = LocalizationManager.Strings.welcome
val logoutText = LocalizationManager.Strings.logout

// Dynamic language switching
LocalizationManager.changeLanguage("fr") // Switches to French instantly
```

### Swift (iOS)

```swift
// Type-safe string retrieval using LocalizationManager.shared
let greeting = LocalizationManager.shared.Strings.hello(to: "Alice")
let welcomeText = LocalizationManager.shared.Strings.welcome
let logoutText = LocalizationManager.shared.logout

// Dynamic language switching
LocalizationManager.shared.changeLanguage(languageCode: "fr") // Switches to French instantly
let currentLang = LocalizationManager.shared.getCurrentLanguage()
```

---

## 🚀 Running the Apps

- **Android app**: `./gradlew :androidApp:assembleDebug`
- **Desktop app**:
  - Hot reload: `./gradlew :desktopApp:hotRun --auto`
  - Standard run: `./gradlew :desktopApp:run`
- **iOS app**: Open `iosApp/iosApp.xcodeproj` in Xcode and run.

---

## Learn More

- [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html)
- [Compose Multiplatform](https://www.jetbrains.com/compose-multiplatform)
