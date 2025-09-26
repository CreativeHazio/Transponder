package com.upwork.transponder.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage

@Composable
fun FriendCardView(
    imageUrl: String,
    name: String,
    message: String,
    lastTimeStamp: String,
    unread: Int? = null,
    onClick: () -> Unit
) {

    val interactionSource = remember { MutableInteractionSource() }

    Row(
        modifier = Modifier.fillMaxWidth()
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {
                onClick()
            },
        verticalAlignment = Alignment.CenterVertically
    ) {

        AsyncImage(
            modifier = Modifier.size(50.dp)
                .clip(CircleShape),
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.size(10.dp))
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.bodyLarge,
                minLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.size(4.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                minLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Column(
//            modifier = Modifier.weight(1f)
            horizontalAlignment = Alignment.End
        ) {
            //Add an extension function to Long to convert it to a date and time string
            Text(
                text = lastTimeStamp,
                style = MaterialTheme.typography.labelLarge
            )
            if (unread != null) {
                Spacer(Modifier.size(4.dp))
                Box(
                    modifier = Modifier.size(16.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ){
                    Text(
                        fontSize = 8.sp,
                        color = Color.White,
                        text = unread.toString(),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}