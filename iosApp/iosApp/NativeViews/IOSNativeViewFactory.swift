import SwiftUI
import ComposeApp

class IOSNativeViewFactory : NativeViewFactory {
    static var shared = IOSNativeViewFactory()
    func createPrimaryButtonView(label: String, onClick: @escaping () -> Void) -> UIViewController {
        let view = PrimaryButton(label: label, onclick: onClick)
        return UIHostingController(rootView: view)
    }
}
