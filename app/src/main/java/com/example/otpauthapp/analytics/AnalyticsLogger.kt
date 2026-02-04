package com.example.otpauthapp.analytics

import timber.log.Timber

object AnalyticsLogger {

    fun logOtpGenerated(email: String) {
        Timber.d("OTP generated for $email")
    }

    fun logOtpSuccess(email: String) {
        Timber.d("OTP validation SUCCESS for $email")
    }

    fun logOtpFailure(email: String) {
        Timber.d("OTP validation FAILURE for $email")
    }

    fun logLogout(email: String) {
        Timber.d("User logged out: $email")
    }
}
