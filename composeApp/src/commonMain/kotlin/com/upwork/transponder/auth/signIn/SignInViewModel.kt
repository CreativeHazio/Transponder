package com.upwork.transponder.auth.signIn

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

sealed interface SignInEvents {
    data class SignIn(val email: String, val password: String) : SignInEvents
}

sealed interface SignInResult {
    data object Success : SignInResult
    data class Error(val message: String) : SignInResult
}

class SignInViewModel(
) : ViewModel() {

    private val result = Channel<SignInResult>()
    val signInResult = result.receiveAsFlow()

    fun onEvent(event: SignInEvents) {
        when(event) {
            is SignInEvents.SignIn -> signIn(event.email, event.password)
        }
    }

    private fun signIn(email: String, password: String) {
        viewModelScope.launch {
            try {
                val authResults = Firebase.auth.signInWithEmailAndPassword(
                    email = email,
                    password = password
                )

                if (authResults.user != null) {
                    result.trySend(SignInResult.Success)
                }
            } catch (e: Exception) {
                result.trySend(SignInResult.Error(e.message ?: "Unknown Error"))
            }
        }
    }

}