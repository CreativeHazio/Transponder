package com.upwork.transponder.platform.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.UIKitViewController
import com.upwork.transponder.LocalNativeViewFactory

@Composable
actual fun PrimaryButton(
    modifier: Modifier,
    label: String,
    onClick: () -> Unit
) {

    val factory = LocalNativeViewFactory.current
    UIKitViewController(
        modifier = modifier
            .width(200.dp)
            .height(50.dp),
        factory = {
            factory.createPrimaryButtonView(
                label = label,
                onClick = onClick
            )
        }
    )

}