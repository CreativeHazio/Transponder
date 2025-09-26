package com.upwork.transponder.chat

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import transponder.composeapp.generated.resources.Res
import transponder.composeapp.generated.resources.attachment
import transponder.composeapp.generated.resources.camera
import transponder.composeapp.generated.resources.send

@Composable
fun TypeTextField(
    modifier: Modifier,
    onSend: (String) -> Unit
) {

    var value by remember { mutableStateOf("") }
    val interactionSource = remember { MutableInteractionSource() }

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            modifier = Modifier.weight(1f),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            shape = RoundedCornerShape(8.dp),
            leadingIcon = {
                Row {
                    // Camera, Import Icons
                    IconButton(
                        onClick = {

                        }
                    ) {
                        Icon(
                            painter = painterResource(resource = Res.drawable.camera),
                            contentDescription = "Search"
                        )
                    }
                    Spacer(Modifier.size(4.dp))
                    IconButton(
                        onClick = {

                        }
                    ) {
                        Icon(
                            painter = painterResource(resource = Res.drawable.attachment),
                            contentDescription = "Search"
                        )
                    }
                }
            },
            value = value,
            onValueChange = {
                value = it
            },
            placeholder = {
                Text("Type...")
            },
        )

        IconButton(
            modifier = Modifier.size(50.dp)
                .clip(CircleShape),
            onClick = {
                onSend(value)
                value = ""
            },
            enabled = value.isNotEmpty(),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                disabledContainerColor = Color.Transparent,
                disabledContentColor = Color.Gray
            )
        ) {
            // Send Icon
            Icon(
                painter = painterResource(Res.drawable.send),
                contentDescription = "Send Message"
            )
        }
    }
}