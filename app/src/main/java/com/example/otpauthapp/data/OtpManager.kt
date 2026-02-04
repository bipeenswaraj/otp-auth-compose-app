package com.example.otpauthapp.data

import timber.log.Timber
import kotlin.random.Random

data class OtpData(
    val code: String,
    val expiryTime: Long,
    var attemptsLeft: Int
)

sealed class OtpValidationResult {

    object Success : OtpValidationResult()

    data class Failure(val attemptsLeft: Int) : OtpValidationResult()

    data class Expired(val attemptsLeft: Int) : OtpValidationResult()

    object AttemptsExceeded : OtpValidationResult()

    object NoOtpGenerated : OtpValidationResult()
}

class OtpManager {

    // Stores OTP info per email
    private val otpStore = mutableMapOf<String, OtpData>()

    fun generateOtp(email: String): String {
        val otp = Random.nextInt(100000, 999999).toString()
        val expiry = System.currentTimeMillis() + 60_000

        otpStore[email] = OtpData(
            code = otp,
            expiryTime = expiry,
            attemptsLeft = 3
        )

        Timber.tag("OTP_FLOW").d("OTP for $email is $otp")
        Timber.tag("OTP_FLOW").i("EVENT: OTP_GENERATED")

        return otp
    }


    fun validateOtp(email: String, enteredOtp: String): OtpValidationResult {
        val data = otpStore[email] ?: return OtpValidationResult.NoOtpGenerated
        return when {
            data == null -> OtpValidationResult.NoOtpGenerated

            System.currentTimeMillis() > data.expiryTime ->
                OtpValidationResult.Expired(data.attemptsLeft)

            data.attemptsLeft <= 0 ->
                OtpValidationResult.AttemptsExceeded

            data.code == enteredOtp ->
                OtpValidationResult.Success

            else -> {
                data.attemptsLeft--
                OtpValidationResult.Failure(data.attemptsLeft)
            }
        }

    }
    fun getExistingOtp(email: String): String {
        return otpStore[email]?.code ?: "------"
    }

}
