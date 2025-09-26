package com.upwork.transponder.auth.signUp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

sealed interface SignUpEvents {
    data class SignUp(val email: String, val password: String, val userName: String) : SignUpEvents
}

sealed interface SignUpResult {
    data object Success : SignUpResult
    data class Error(val message: String) : SignUpResult
}

class SignUpViewModel(
) : ViewModel() {

    private val result = Channel<SignUpResult>()
    val signUpResult = result.receiveAsFlow()

    fun onEvent(event: SignUpEvents) {
        when(event) {
            is SignUpEvents.SignUp -> signUp(event.email, event.password, event.userName)
        }
    }

    private fun signUp(email: String, password: String, userName: String) {
        viewModelScope.launch {
            val authResults = Firebase.auth.createUserWithEmailAndPassword(
                email = email,
                password = password
            )

            if (authResults.user != null) {
                result.trySend(SignUpResult.Success)
            } else {
                result.trySend(SignUpResult.Error("Unknown Error"))
            }
        }
    }

}