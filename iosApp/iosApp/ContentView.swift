import SwiftUI
import SharedLogic

struct ContentView: View {
    @State private var showContent = false
    @State private var currentLanguage = LocalizationManager.shared.getCurrentLanguage()
    @State private var greetingText = Greeting().greet()

    var body: some View {
        VStack(spacing: 20) {
            Button("Click me!") {
                withAnimation {
                    showContent = !showContent
                }
            }

            if showContent {
                VStack(spacing: 16) {
                    Image(systemName: "swift")
                        .font(.system(size: 150))
                        .foregroundColor(.accentColor)
                    
                    Text(" \(LocalizationManager.shared.Strings.hello(to: "Swift ui"))")

                    Button("Current language is \(currentLanguage)") {
                        let baseLang = String(currentLanguage.prefix(2)).lowercased()
                        let nextLang = baseLang == "en" ? "fr" : "en"
                        LocalizationManager.shared.changeLanguage(languageCode: nextLang)
                        currentLanguage = LocalizationManager.shared.getCurrentLanguage()
                        greetingText = Greeting().greet()
                    }
                    .buttonStyle(.borderedProminent)
                }
                .transition(.move(edge: .top).combined(with: .opacity))
            }
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .top)
        .padding()
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        let _ = LocalizationManager.shared.start()
        return ContentView()
    }
}
