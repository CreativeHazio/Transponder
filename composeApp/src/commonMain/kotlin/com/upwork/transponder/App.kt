package com.upwork.transponder

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.upwork.transponder.auth.signIn.SignInScreen
import com.upwork.transponder.auth.signIn.SignInViewModel
import com.upwork.transponder.auth.signUp.SignUpScreen
import com.upwork.transponder.auth.signUp.SignUpViewModel
import com.upwork.transponder.chat.Chat
import com.upwork.transponder.chat.ChatDetailScreen
import com.upwork.transponder.chat.ChatDetailViewModel
import com.upwork.transponder.chat.ChatScreen
import com.upwork.transponder.chat.ChatViewModel
import com.upwork.transponder.profile.ProfileScreen
import com.upwork.transponder.profile.ProfileViewModel
import com.upwork.transponder.theme.TransponderTheme
import kotlinx.serialization.Serializable
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

import transponder.composeapp.generated.resources.Res
import transponder.composeapp.generated.resources.call
import transponder.composeapp.generated.resources.chat
import transponder.composeapp.generated.resources.notification
import transponder.composeapp.generated.resources.user

sealed interface Screens {
    @Serializable
    data object Home: Screens
    @Serializable
    data object SignUpScreen: Screens
    @Serializable
    data object SignInScreen: Screens
    @Serializable
    data object Call: Screens
    @Serializable
    data object Notifications: Screens
    @Serializable
    data object Chats: Screens
    @Serializable
    data class ChatDetail(val chatId: String): Screens
    @Serializable
    data object Profile: Screens

    fun getMainScreensForNavBar() : List<Screens> {
        return listOf(
            Chats, Call, Notifications, Profile
        )
    }
}

@Composable
@Preview
fun App(
    navController: NavHostController = rememberNavController()
) {

    TransponderTheme {

        val signUpViewModel = koinViewModel<SignUpViewModel>()
        val signInViewModel = koinViewModel<SignInViewModel>()
        val chatViewModel = koinViewModel<ChatViewModel>()
        val chatDetailViewModel = koinViewModel<ChatDetailViewModel>()
        val profileViewModel = koinViewModel<ProfileViewModel>()

        val bottomNavBarState = rememberSaveable { (mutableStateOf(false)) }

        val currentBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = currentBackStackEntry?.destination?.route

        when(currentRoute) {
            Screens.Chats::class.qualifiedName -> {
                bottomNavBarState.value = true
            }
            Screens.Call::class.qualifiedName -> {
                bottomNavBarState.value = true
            }
            Screens.Notifications::class.qualifiedName -> {
                bottomNavBarState.value = true
            }
            Screens.Profile::class.qualifiedName -> {
                bottomNavBarState.value = true
            }
            else -> {
                bottomNavBarState.value = false
            }
        }


        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {},
            bottomBar = {
                AnimatedVisibility(
                    visible = bottomNavBarState.value,
                    enter = slideInVertically(initialOffsetY = { it }),
                    exit = slideOutVertically(targetOffsetY = { it }),
                ) {
                    NavigationBar {
                        Screens.Home.getMainScreensForNavBar().forEach {
                            NavigationBarItem(
                                selected = currentRoute == it::class.qualifiedName,
                                onClick = {
                                    navController.navigate(it) {
                                        popUpTo(Screens.Chats) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    when(it) {
                                        Screens.Chats -> {
                                            Icon(
                                                painter = painterResource(resource = Res.drawable.chat),
                                                contentDescription = "Chat"
                                            )
                                        }
                                        Screens.Call -> {
                                            Icon(
                                                painter = painterResource(resource = Res.drawable.call),
                                                contentDescription = "Call"
                                            )
                                        }
                                        Screens.Notifications -> {
                                            Icon(
                                                painter = painterResource(resource = Res.drawable.notification),
                                                contentDescription = "Notifications"
                                            )
                                        }
                                        Screens.Profile -> {
                                            Icon(
                                                painter = painterResource(resource = Res.drawable.user),
                                                contentDescription = "Profile"
                                            )
                                        }
                                        else -> {}
                                    }
                                },
                                label = {
                                    when(it) {
                                        Screens.Chats -> {
                                            Text(
                                                "Chat",
                                                style = MaterialTheme.typography.labelLarge
                                            )
                                        }
                                        Screens.Call -> {
                                            Text(
                                                "Calls",
                                                style = MaterialTheme.typography.labelLarge
                                            )
                                        }
                                        Screens.Notifications -> {
                                            Text(
                                                "Notifications",
                                                style = MaterialTheme.typography.labelLarge
                                            )
                                        }
                                        Screens.Profile -> {
                                            Text(
                                                "Profile",
                                                style = MaterialTheme.typography.labelLarge
                                            )
                                        }
                                        else -> {}
                                    }
                                },
                                colors = NavigationBarItemDefaults.colors(),
                            )
                        }
                    }
                }

            }
        ) { innerPadding ->

//            val startDestination = if (Firebase.auth.currentUser == null) Screens.Authentication else Screens.Chat

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {

                NavHost(
                    navController = navController,
                    startDestination = Screens.Chats
                ) {
                    composable<Screens.SignUpScreen> {
                        SignUpScreen(signUpViewModel, navController)
                    }
                    composable<Screens.SignInScreen> {
                        SignInScreen(signInViewModel, navController)
                    }
                    composable<Screens.Chats> { ChatScreen(chatViewModel, navController) }
                    composable<Screens.Profile> { ProfileScreen() }
                    composable<Screens.ChatDetail> {
                        val args = it.toRoute<Screens.ChatDetail>()
                        ChatDetailScreen(
                            navController,
                            args.chatId,
                            chatDetailViewModel
                        )
                    }
                }

            }

        }

    }


}