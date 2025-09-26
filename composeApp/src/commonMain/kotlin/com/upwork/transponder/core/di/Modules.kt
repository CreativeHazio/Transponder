package com.upwork.transponder.core.di

import com.upwork.transponder.auth.signIn.SignInViewModel
import com.upwork.transponder.auth.signUp.SignUpViewModel
import com.upwork.transponder.chat.ChatDetailViewModel
import com.upwork.transponder.chat.ChatViewModel
import com.upwork.transponder.profile.ProfileViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule = module {
    viewModelOf(::SignUpViewModel)
    viewModelOf(::SignInViewModel)
    viewModelOf(::ProfileViewModel)
    viewModelOf(::ChatViewModel)
    viewModelOf(::ChatDetailViewModel)
}