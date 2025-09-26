package com.upwork.transponder.chat.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FireChats(
    @SerialName("id")
    val id: String,
    @SerialName("members")
    val members: List<String>,
    @SerialName("lastMessage")
    val lastMessage: String? = null,
    @SerialName("lastMessageTimestamp")
    val lastMessageTimestamp: Long? = null
)
