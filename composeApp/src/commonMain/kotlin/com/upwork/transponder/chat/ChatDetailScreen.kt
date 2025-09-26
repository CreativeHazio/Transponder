package com.upwork.transponder.chat

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import transponder.composeapp.generated.resources.Res
import transponder.composeapp.generated.resources.back
import transponder.composeapp.generated.resources.call
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class, ExperimentalUuidApi::class)
@Composable
fun ChatDetailScreen(
    navController: NavHostController,
    chatId: String,
    chatDetailViewModel: ChatDetailViewModel
) {
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val interactionSource = remember { MutableInteractionSource() }
    val focusManager = LocalFocusManager.current

    val state by chatDetailViewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        chatDetailViewModel.onEvent(ChatDetailEvent.LoadMessages(chatId))
    }

    if (state.usersInChat.isEmpty())
        return

    LaunchedEffect(state.messages ) {
        coroutineScope.launch {
            listState.scrollToItem(state.messages.size) // start at bottom
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
            .imePadding()
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {
                focusManager.clearFocus()
            }
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Back button
            IconButton(
                onClick = { navController.navigateUp() }
            ) {
                Icon(
                    painter = painterResource(Res.drawable.back),
                    contentDescription = "Go back to chat screen"
                )
            }

            // Picture and name
            Row(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape),
                    model = if (state.usersInChat.size <= 1) state.usersInChat[0].profilePictureUrl else null, //else group photo
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = if (state.usersInChat.size <= 1) state.usersInChat[0].name else "Group name",
                    style = MaterialTheme.typography.headlineMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Call button
            IconButton(
                onClick = { /* Call action */ }
            ) {
                Icon(
                    painter = painterResource(Res.drawable.call),
                    contentDescription = "Start a call"
                )
            }
        }

        LazyColumn (
            state = listState,
            modifier = Modifier.weight(1f)
                .padding(start = 16.dp, end = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ){
            items(state.messages) { chatMessage ->
                ChatBubble(
                    name = if (chatMessage.senderId == "user1") "You" else if (state.usersInChat.size > 1) "Name from group"
                        else state.usersInChat[0].name,
                    message = chatMessage.text,
                    isCurrentUser = chatMessage.senderId == "user1" // ==currentUserId
                )
            }
        }
        TypeTextField(
            modifier = Modifier.fillMaxWidth()
            .padding(start = 8.dp, end = 5.dp, bottom = 10.dp, top = 10.dp),
            onSend = {
                // TODO: Viewmodel send message, add a different logic for sending in groups for chatMessage to also include senderName
                // Add logic to display the message as loading
                chatDetailViewModel.onEvent(ChatDetailEvent.SendMessage(
                    chatId,
                    ChatMessage(
                        id = Uuid.random().toString(),
                        senderId = "user1", // currentUserId
                        text = it,
                        attachedFile = null,
                        timestamp = Clock.System.now().toEpochMilliseconds()
                    )
                ))

            }
        )
    }

    DisposableEffect(Unit) {
        onDispose {
            chatDetailViewModel.onEvent(ChatDetailEvent.ClearData)
        }
    }
}