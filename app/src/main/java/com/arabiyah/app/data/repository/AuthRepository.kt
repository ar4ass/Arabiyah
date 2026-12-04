package com.arabiyah.app.data.repository

import com.arabiyah.app.data.model.UserAccount
import kotlinx.coroutines.flow.StateFlow

/**
 * Hasil proses autentikasi agar UI bisa menampilkan sukses atau pesan error dengan jelas.
 */
sealed interface AuthResult {
    data class Success(val user: UserAccount) : AuthResult
    data class Error(val message: String) : AuthResult
}

/**
 * Kontrak repository autentikasi.
 * Dengan memisahkan interface ini, implementasi dapat diganti ke Firebase Authentication
 * tanpa perlu mengubah kode UI maupun ViewModel.
 */
interface AuthRepository {
    val currentUser: StateFlow<UserAccount?>

    suspend fun login(email: String, password: String): AuthResult

    suspend fun register(name: String, email: String, password: String): AuthResult

    fun logout()

    fun dispose() {}
}
