package com.upwork.transponder.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.NonCancellable.start

@Composable
fun ChatBubble(
    name: String,
    message: String,
    isCurrentUser: Boolean
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isCurrentUser) Arrangement.End else Arrangement.Start
    ) {

        Column(
            modifier = Modifier.widthIn(200.dp, 300.dp),
        ) {
            Text(
                modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp),
                text = name,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = if (isCurrentUser) TextAlign.End else TextAlign.Start,
            )
            Spacer(Modifier.size(4.dp))
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = message,
                readOnly = true,
                shape = RoundedCornerShape(8.dp),
                onValueChange = { },
                textStyle = MaterialTheme.typography.bodyLarge,
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedContainerColor = if (isCurrentUser) MaterialTheme.colorScheme.surfaceVariant
                    else MaterialTheme.colorScheme.primaryContainer,
                    unfocusedContainerColor = if (isCurrentUser) MaterialTheme.colorScheme.surfaceVariant
                    else MaterialTheme.colorScheme.primaryContainer,
                ),
            )
        }

    }

}