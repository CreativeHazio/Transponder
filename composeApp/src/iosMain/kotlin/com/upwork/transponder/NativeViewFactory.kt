package com.upwork.transponder

import platform.UIKit.UIViewController

interface NativeViewFactory {
    fun createPrimaryButtonView(
        label: String,
        onClick: () -> Unit
    ) : UIViewController
}