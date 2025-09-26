package com.upwork.transponder.chat.data

import com.upwork.transponder.chat.Chat
import com.upwork.transponder.chat.ChatMessage
import com.upwork.transponder.core.model.User
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth

fun FireUser.toUser(): User? {
    return User(
        id = id,
        name = name,
        email = email,
        hashedPassword = hashedPassword
    )
}

fun FireChatMessages.toChatMessage(): ChatMessage {
    return ChatMessage(
        id = id,
        senderId = senderId,
        text = text,
        attachedFile = attachedFile,
        timestamp = timestamp
    )
}

fun ChatMessage.toFireChatMessages(): FireChatMessages {
    return FireChatMessages(
        id = id,
        senderId = senderId,
        text = text,
        attachedFile = attachedFile,
        timestamp = timestamp
    )
}
