package com.example.otpauthapp.viewmodel

import AuthState
import androidx.lifecycle.ViewModel
import com.example.otpauthapp.analytics.AnalyticsLogger
import com.example.otpauthapp.data.OtpManager
import com.example.otpauthapp.data.OtpValidationResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class AuthViewModel : ViewModel() {

    private val otpManager = OtpManager()

    private val _uiState = MutableStateFlow<AuthState>(AuthState.EmailEntry)
    val uiState: StateFlow<AuthState> = _uiState.asStateFlow()

    fun sendOtp(email: String) {
        val generatedOtp = otpManager.generateOtp(email)

        _uiState.value = AuthState.OtpEntry(
            email = email,
            debugOtp = generatedOtp,
            attemptsLeft = 3
        )
    }


    fun verifyOtp(email: String, enteredOtp: String) {
        when (val result = otpManager.validateOtp(email, enteredOtp)) {

            is OtpValidationResult.Success -> {
                AnalyticsLogger.logOtpSuccess(email)
                _uiState.value = AuthState.Session(
                    email = email,
                    sessionStartTime = System.currentTimeMillis()
                )
            }

            is OtpValidationResult.Expired -> {
                _uiState.value = AuthState.OtpEntry(
                    email = email,
                    debugOtp = "",
                    errorMessage = "OTP expired",
                    isExpired = true
                )
            }

            is OtpValidationResult.AttemptsExceeded -> {
                _uiState.value = AuthState.OtpEntry(
                    email = email,
                    debugOtp = "",
                    attemptsLeft = 0,
                    errorMessage = "Maximum attempts exceeded"
                )
            }

            is OtpValidationResult.Failure -> {
                AnalyticsLogger.logOtpFailure(email)
                _uiState.value = AuthState.OtpEntry(
                    email = email,
                    debugOtp = "",
                    attemptsLeft = result.attemptsLeft,
                    errorMessage = "Incorrect OTP"
                )
            }

            is OtpValidationResult.NoOtpGenerated -> {
                _uiState.value = AuthState.EmailEntry
            }
        }
    }


    fun resendOtp(email: String) {
        sendOtp(email)
    }

    fun logout() {
        val current = _uiState.value
        if (current is AuthState.Session) {
            AnalyticsLogger.logLogout(current.email)
        }
        _uiState.value = AuthState.EmailEntry
    }
}
