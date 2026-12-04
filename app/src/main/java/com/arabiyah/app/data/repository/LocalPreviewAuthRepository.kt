package com.arabiyah.app.data.repository

import com.arabiyah.app.data.model.UserAccount
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Implementasi sementara di memori untuk menguji alur UI Register, Login, dan Logout
 * sebelum Firebase Authentication dihubungkan pada bagian integrasi berikutnya.
 */
class LocalPreviewAuthRepository : AuthRepository {

    private data class StoredAccount(
        val user: UserAccount,
        val password: String
    )

    private val accountsByEmail = mutableMapOf<String, StoredAccount>()
    private val _currentUser = MutableStateFlow<UserAccount?>(null)
    override val currentUser: StateFlow<UserAccount?> = _currentUser.asStateFlow()

    override suspend fun login(email: String, password: String): AuthResult {
        delay(350)
        val normalizedEmail = email.trim().lowercase()
        val stored = accountsByEmail[normalizedEmail]
        if (stored == null || stored.password != password) {
            return AuthResult.Error("Email atau kata sandi salah. Pastikan akun sudah didaftarkan.")
        }
        _currentUser.value = stored.user
        return AuthResult.Success(stored.user)
    }

    override suspend fun register(name: String, email: String, password: String): AuthResult {
        delay(350)
        val normalizedEmail = email.trim().lowercase()
        if (accountsByEmail.containsKey(normalizedEmail)) {
            return AuthResult.Error("Email sudah terdaftar. Silakan masuk dengan akun tersebut.")
        }
        val newUser = UserAccount(
            uid = "local-${accountsByEmail.size + 1}",
            name = name.trim(),
            email = normalizedEmail
        )
        accountsByEmail[normalizedEmail] = StoredAccount(user = newUser, password = password)
        _currentUser.value = newUser
        return AuthResult.Success(newUser)
    }

    override fun logout() {
        _currentUser.value = null
    }
}
