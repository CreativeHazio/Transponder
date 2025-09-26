package com.upwork.transponder.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.upwork.transponder.Screens
import org.jetbrains.compose.resources.painterResource
import transponder.composeapp.generated.resources.Res
import transponder.composeapp.generated.resources.group
import transponder.composeapp.generated.resources.search

@Composable
fun ChatScreen(
    chatViewModel: ChatViewModel,
    navController: NavHostController
) {

    val state = chatViewModel.state.collectAsState()
    val events = chatViewModel::onEvent

    Column(
        modifier = Modifier.fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            //Search and Group icon
            IconButton(
                onClick = {

                }
            ) {
                Icon(
                    painter = painterResource(resource = Res.drawable.search),
                    contentDescription = "Search"
                )
            }
            Spacer(Modifier.size(4.dp))
            IconButton(
                onClick = {

                }
            ) {
                Icon(
                    painter = painterResource(resource = Res.drawable.group),
                    contentDescription = "Search"
                )
            }
        }

        Spacer(Modifier.size(20.dp))

        Text(
            "Chats",
            style = MaterialTheme.typography.displayLarge
        )
        Spacer(Modifier.size(20.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // List of chats from firestore query
            items(state.value.chats) {
                FriendCardView(
                    imageUrl = it.receiver?.profilePictureUrl ?: "",
                    name = it.receiver?.name ?: "",
                    message = it.lastMessage ?: "",
                    lastTimeStamp = it.lastMessageTimestamp.toString(),
                    unread = 3
                ) {
                    navController.navigate(Screens.ChatDetail(
                        it.id
                    ))
                }
            }
        }
    }
}