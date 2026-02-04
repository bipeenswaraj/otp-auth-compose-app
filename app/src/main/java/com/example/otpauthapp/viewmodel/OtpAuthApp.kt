package com.example.otpauthapp.viewmodel

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.otpauthapp.ui.LoginScreen
import com.example.otpauthapp.ui.OtpScreen
import com.example.otpauthapp.ui.SessionScreen

@Composable
fun OtpAuthApp(viewModel: AuthViewModel = viewModel()) {

    val state by viewModel.uiState.collectAsState()

    when (state) {
        is AuthState.EmailEntry -> LoginScreen(viewModel)
        is AuthState.OtpEntry -> OtpScreen(state as AuthState.OtpEntry, viewModel)
        is AuthState.Session -> SessionScreen(state as AuthState.Session, viewModel)
    }
}

