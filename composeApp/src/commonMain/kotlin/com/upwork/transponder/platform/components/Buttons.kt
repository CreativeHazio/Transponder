package com.upwork.transponder.platform.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun PrimaryButton(modifier: Modifier, label: String, onClick: () -> Unit)