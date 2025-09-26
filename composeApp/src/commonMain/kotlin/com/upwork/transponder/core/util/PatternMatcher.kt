package com.upwork.transponder.core.util

fun isValidEmail(email: String): Boolean {
    val emailPattern = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")
    return email.matches(emailPattern)
}

fun isStrongPassword(password: String): Boolean {
    val passwordPattern =
        Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@\$!%*?&])[A-Za-z\\d@\$!%*?&]{8,}$")
    return password.matches(passwordPattern)
}

fun isValidUsername(username: String): Boolean {
    val usernamePattern = Regex("^[a-zA-Z0-9_]{3,15}$")
    return username.matches(usernamePattern)
}