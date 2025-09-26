package com.upwork.transponder.chat.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FireChatMessages(
    @SerialName("id")
    val id: String,
    // User id of the sender
    @SerialName("senderId")
    val senderId: String,
    @SerialName("text")
    val text: String,
    @SerialName("attachedFile")
    val attachedFile: String? = null,
    @SerialName("timestamp")
    val timestamp: Long
)
