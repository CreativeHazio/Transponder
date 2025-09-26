import SwiftUI

struct PrimaryButton: View {
    var label: String
    var onclick: () -> Void
    
    var body: some View {
        Button(action: onclick) {
            Text(label)
                .font(.headline)
        }
    }
}
