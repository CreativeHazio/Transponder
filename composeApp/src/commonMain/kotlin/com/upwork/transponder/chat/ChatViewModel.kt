package com.upwork.transponder.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upwork.transponder.chat.data.FireChats
import com.upwork.transponder.chat.data.FireUser
import com.upwork.transponder.chat.data.toUser
import com.upwork.transponder.core.model.User
import com.upwork.transponder.core.util.formatTimeFromMillis
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.Direction
import dev.gitlive.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.ExperimentalTime

data class ChatState(
    val chats: List<Chat> = emptyList(),
    val users: List<User> = emptyList(),
    val messages: List<ChatMessage> = emptyList(),
    val selectedChat: Chat? = null,
    val selectedMessage: ChatMessage? = null
)

sealed interface ChatEvent{
    data object LoadAllChats : ChatEvent
}
class ChatViewModel : ViewModel() {

    private val _state = MutableStateFlow(ChatState())
    val state = _state.asStateFlow()

    init {
        onEvent(ChatEvent.LoadAllChats)
    }

    fun onEvent(event: ChatEvent) {
        when(event) {
            ChatEvent.LoadAllChats -> loadAllChats()
        }
    }

    @OptIn(ExperimentalTime::class)
    private fun loadAllChats() {
        viewModelScope.launch(Dispatchers.IO) {

            Firebase.firestore.collection("chats")
                .where {
                    "members" contains "user1"
                }
                .orderBy("lastMessageTimestamp", Direction.DESCENDING)
                .snapshots
                .collect { snapshot ->
                    val fireChats = snapshot.documents.mapNotNull { doc ->
                        doc.data<FireChats>()
                    }

                    println("fireChats: $fireChats")

                    val chatsWithUsers = fireChats.map { fireChat ->
                        val chatReceiverInfo = fireChat.members
                            .filter { it != "user1" } // exclude self
                            .mapNotNull { fetchUser(it) }

                        Chat(
                            id = fireChat.id,
                            members = fireChat.members,
                            lastMessage = fireChat.lastMessage,
                            lastMessageTimestamp = formatTimeFromMillis(fireChat.lastMessageTimestamp!!),
                            receiver = chatReceiverInfo[0]
                        )
                    }

                    _state.update {
                        it.copy(
                            chats = chatsWithUsers
                        )
                    }
                }

        }
    }

    private suspend fun fetchUser(userId: String): User? {
        val userDoc = Firebase.firestore.collection("users").document(userId).get()
        return if (userDoc.exists) {
            userDoc.data<FireUser>().toUser()
        } else null
    }

}