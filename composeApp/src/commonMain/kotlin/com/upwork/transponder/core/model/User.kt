package com.upwork.transponder.core.model

import kotlinx.serialization.Serializable

data class User(
    val id: String,
    val profilePictureUrl: String? = null,
    val name: String,
    val email: String,
    val hashedPassword: String,
)
