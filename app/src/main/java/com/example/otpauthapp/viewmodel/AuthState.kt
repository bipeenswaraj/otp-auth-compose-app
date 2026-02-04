sealed class AuthState {

    object EmailEntry : AuthState()

    data class OtpEntry(
        val email: String,
        val debugOtp: String = "",
        val attemptsLeft: Int = 3,
        val errorMessage: String? = null,
        val isExpired: Boolean = false
    ) : AuthState()

    data class Session(
        val email: String,
        val sessionStartTime: Long
    ) : AuthState()
}
