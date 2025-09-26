package com.upwork.transponder.auth.signIn

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.upwork.transponder.Screens
import com.upwork.transponder.core.presentation.LabelAndTextfield
import com.upwork.transponder.core.util.isStrongPassword
import com.upwork.transponder.core.util.isValidEmail
import com.upwork.transponder.platform.components.PrimaryButton

@Composable
fun SignInScreen(
    signInViewModel: SignInViewModel,
    navController: NavHostController
) {

    val signInResult by signInViewModel.signInResult.collectAsState(initial = null)

    signInResult?.let {
        when(it) {
            SignInResult.Success -> {
                navController.navigate(Screens.Chats) {
                    popUpTo(Screens.SignInScreen) {
                        inclusive = true
                    }
                }
            }
            is SignInResult.Error -> {
                // TODO: Show native error toast
            }
        }
    }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val emailError = email.isNotEmpty() && !isValidEmail(email)
    val passwordError = password.isNotEmpty() && !isStrongPassword(password)

    Column(
        modifier =  Modifier.fillMaxSize()
            .padding(16.dp)
            .padding(top = 16.dp),
    ) {

        Text(
            text = "Transponder",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Start,
        )
        Spacer(modifier = Modifier.size(18.dp))
        Text(
            text = "Sign In",
            style = MaterialTheme.typography.displayLarge,
            textAlign = TextAlign.Start,
        )
        Spacer(modifier = Modifier.size(30.dp))
        LabelAndTextfield(
            modifier = Modifier.fillMaxWidth(),
            label = "Email",
            placeholder = "e.g kiekie006@gmail.com",
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedPlaceholderColor = Color.Gray,
                unfocusedPlaceholderColor = Color.Gray,
            ),
            value = email,
            onValueChange = {
                email = it
            }
        )
        Spacer(modifier = Modifier.size(30.dp))
        LabelAndTextfield(
            modifier = Modifier.fillMaxWidth(),
            label = "Password",
            placeholder = null,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
            ),
            isPasswordField = true,
            value = password,
            onValueChange = {
                password = it
            }
        )
        Spacer(modifier = Modifier.size(30.dp))
        PrimaryButton(
            modifier = Modifier.width(100.dp)
                .align(Alignment.End),
            label = "Done",
        ) {
            if (emailError) {

            } else if (passwordError) {

            } else {
                signInViewModel.onEvent(SignInEvents.SignIn(email, password))
            }
        }
        Spacer(modifier = Modifier.size(15.dp))
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = "Don't have an account?",
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyLarge
        )
        TextButton(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(0.dp),
            onClick = {
                navController.navigate(Screens.SignUpScreen)
            }
        ) {
            Text(
                text = "Sign Up",
                style = MaterialTheme.typography.headlineMedium,
            )
        }
    }
}