package com.arabiyah.app.viewmodel

/**
 * Kumpulan fungsi validasi input form autentikasi agar mudah diuji dan digunakan ulang.
 */
object AuthValidator {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun validateName(name: String): String? {
        val trimmed = name.trim()
        return when {
            trimmed.isEmpty() -> "Nama lengkap wajib diisi."
            trimmed.length < 2 -> "Nama minimal 2 karakter."
            else -> null
        }
    }

    fun validateEmail(email: String): String? {
        val trimmed = email.trim()
        return when {
            trimmed.isEmpty() -> "Email wajib diisi."
            !EMAIL_REGEX.matches(trimmed) -> "Format email tidak valid."
            else -> null
        }
    }

    fun validatePassword(password: String): String? {
        return when {
            password.isEmpty() -> "Kata sandi wajib diisi."
            password.length < 6 -> "Kata sandi minimal 6 karakter."
            else -> null
        }
    }

    fun validateConfirmPassword(password: String, confirmPassword: String): String? {
        return when {
            confirmPassword.isEmpty() -> "Konfirmasi kata sandi wajib diisi."
            confirmPassword != password -> "Konfirmasi kata sandi tidak cocok."
            else -> null
        }
    }
}
