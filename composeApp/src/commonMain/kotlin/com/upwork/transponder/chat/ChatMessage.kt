package com.upwork.transponder.chat

data class ChatMessage(
    val id: String,
    // User id of the sender
    val senderId: String,
    val text: String,
    val attachedFile: String? = null,
    val timestamp: Long
)
