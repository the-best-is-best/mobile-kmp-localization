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
