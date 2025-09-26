package com.upwork.transponder.chat

import com.upwork.transponder.core.model.User
import kotlinx.serialization.Serializable

// This class represent a chat which can include two or more users
data class Chat(
    val id: String,
    val members: List<String>,
    val lastMessage: String? = null,
    val lastMessageTimestamp: String? = null,
    val receiver: User? = null
)
