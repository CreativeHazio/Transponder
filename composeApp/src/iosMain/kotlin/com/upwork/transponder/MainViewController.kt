package com.upwork.transponder

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.window.ComposeUIViewController
import com.upwork.transponder.core.di.initKoin
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.initialize

val LocalNativeViewFactory = staticCompositionLocalOf<NativeViewFactory> {
    error("No LocalNativeViewFactory provided")
}

fun MainViewController(
    nativeViewFactory: NativeViewFactory
) = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    CompositionLocalProvider(LocalNativeViewFactory provides nativeViewFactory) {
        App()
    }
}

fun initialize() {
    Firebase.initialize()
}