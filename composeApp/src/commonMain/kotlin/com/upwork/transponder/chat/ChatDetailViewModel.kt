package com.upwork.transponder.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upwork.transponder.chat.data.FireChatMessages
import com.upwork.transponder.chat.data.FireChats
import com.upwork.transponder.chat.data.FireUser
import com.upwork.transponder.chat.data.toChatMessage
import com.upwork.transponder.chat.data.toFireChatMessages
import com.upwork.transponder.chat.data.toUser
import com.upwork.transponder.core.model.User
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.Direction
import dev.gitlive.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid


data class ChatDetailState(
    val messages: List<ChatMessage> = emptyList(),
    val usersInChat: List<User> = emptyList()
)

sealed interface ChatDetailEvent {
    data class LoadMessages(val chatId: String) : ChatDetailEvent
    data class SendMessage(val chatId: String, val chatMessage: ChatMessage) : ChatDetailEvent
    data object ClearData : ChatDetailEvent
}
class ChatDetailViewModel() : ViewModel() {

    private val _state = MutableStateFlow(ChatDetailState())
    val state = _state.asStateFlow()

    fun onEvent(event: ChatDetailEvent) {
        when(event) {
            is ChatDetailEvent.LoadMessages -> loadMessages(event.chatId)
            is ChatDetailEvent.SendMessage -> sendMessage(event.chatId, event.chatMessage)
            ChatDetailEvent.ClearData -> clearData()
        }
    }

    private fun loadMessages(chatId: String) {
        viewModelScope.launch(Dispatchers.IO) {

            Firebase.firestore.collection("chats")
                .document(chatId)
                .snapshots
                .collect {
                    val chat = it.data<FireChats>()

                    if (chat.members.size == 2){
                        val receiver = chat.members.filter {
                            it != "user1" // != currentUserId
                        }
                        val user = fetchUser(receiver[0])

                        user?.let {
                            _state.update {
                                it.copy(
                                    usersInChat = listOf(user)
                                )
                            }
                        }
                    }
                }
        }
        viewModelScope.launch(Dispatchers.IO) {
            Firebase.firestore.collection("chats")
                .document(chatId)
                .collection("chatMessages")
                .orderBy("timestamp", Direction.ASCENDING)
                .snapshots
                .collect {
                    val messages = it.documents.mapNotNull { doc ->
                        doc.data<FireChatMessages>().toChatMessage()
                    }
                    _state.update {
                        it.copy(
                            messages = messages
                        )
                    }

                    println("messages: $messages")
                }
        }
    }

    private suspend fun fetchUser(userId: String) : User? {
        val userDoc = Firebase.firestore.collection("users").document(userId).get()
        return if (userDoc.exists) {
            userDoc.data<FireUser>().toUser()
        } else null
    }

    @OptIn(ExperimentalUuidApi::class)
    private fun sendMessage(chatId: String, chatMessage: ChatMessage) {
        viewModelScope.launch(Dispatchers.IO) {
            // TODO: Send a new message to the chatMessage with the chat id
            // TODO: Update the last sent message to the chat
            val firestore = Firebase.firestore

            firestore.collection("chats")
                .document(chatId)
                .collection("chatMessages")
                .add(
                    chatMessage.toFireChatMessages()
                )

            firestore.collection("chats")
                .document(chatId)
                .update(
                    mapOf(
                        "lastMessage" to chatMessage.text,
                        "lastMessageTimestamp" to chatMessage.timestamp
                    )
                )
        }
    }

    private fun clearData() {
        _state.update {
            it.copy(
                messages = emptyList(),
                usersInChat = emptyList()
            )
        }
    }
}