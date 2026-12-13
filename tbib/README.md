# TBIB - mobile-kmp-localization

Register typed language providers and select a provider by locale, language or fallback. Check isInitialized() before requesting a provider.

This standalone Kotlin 2.5.0 build targets JVM 21. The source packages use `org.github.tbib`. Existing platform targets in the parent project retain their original APIs.

## Build

Run `gradle build` from this directory with Gradle 9.5.1 and JDK 21. Gradle resolves dependencies from Maven Central and Google Maven.

## Modules

- [localization](packages/localization)

The code in this directory is available under the [MIT license](LICENSE).
