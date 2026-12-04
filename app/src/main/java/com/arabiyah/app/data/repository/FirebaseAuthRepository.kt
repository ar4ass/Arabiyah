package com.arabiyah.app.data.repository

import com.arabiyah.app.data.model.UserAccount
import com.google.android.gms.tasks.Task
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/**
 * Implementasi AuthRepository menggunakan Firebase Authentication.
 */
class FirebaseAuthRepository(
    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()
) : AuthRepository {

    private val _currentUser = MutableStateFlow(firebaseAuth.currentUser?.toUserAccount())
    override val currentUser: StateFlow<UserAccount?> = _currentUser.asStateFlow()

    private val authStateListener = FirebaseAuth.AuthStateListener { auth ->
        _currentUser.value = auth.currentUser?.toUserAccount()
    }

    init {
        firebaseAuth.addAuthStateListener(authStateListener)
    }

    override suspend fun login(email: String, password: String): AuthResult {
        return try {
            val result = firebaseAuth
                .signInWithEmailAndPassword(email.trim(), password)
                .awaitResult()
            val user = result.user?.toUserAccount()
                ?: return AuthResult.Error("Gagal membaca data akun dari Firebase.")
            _currentUser.value = user
            AuthResult.Success(user)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            AuthResult.Error(mapFirebaseAuthError(e))
        }
    }

    override suspend fun register(name: String, email: String, password: String): AuthResult {
        val trimmedName = name.trim()
        return try {
            val result = firebaseAuth
                .createUserWithEmailAndPassword(email.trim(), password)
                .awaitResult()
            val firebaseUser = result.user
                ?: return AuthResult.Error("Akun gagal dibuat di Firebase.")

            // Simpan nama lengkap ke profil Firebase Auth agar langsung tersedia setelah registrasi
            val profileUpdates = UserProfileChangeRequest.Builder()
                .setDisplayName(trimmedName)
                .build()
            firebaseUser.updateProfile(profileUpdates).awaitCompletion()

            val registeredUser = UserAccount(
                uid = firebaseUser.uid,
                name = trimmedName,
                email = firebaseUser.email.orEmpty()
            )
            _currentUser.value = registeredUser
            AuthResult.Success(registeredUser)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            AuthResult.Error(mapFirebaseAuthError(e))
        }
    }

    override fun logout() {
        firebaseAuth.signOut()
        _currentUser.value = null
    }

    override fun dispose() {
        firebaseAuth.removeAuthStateListener(authStateListener)
    }

    private fun FirebaseUser.toUserAccount(): UserAccount {
        return UserAccount(
            uid = uid,
            name = displayName.orEmpty(),
            email = email.orEmpty()
        )
    }

    private fun mapFirebaseAuthError(exception: Exception): String {
        return when (exception) {
            is FirebaseAuthWeakPasswordException ->
                "Kata sandi terlalu lemah. Gunakan minimal 6 karakter."
            is FirebaseAuthInvalidCredentialsException ->
                "Email atau kata sandi tidak valid atau salah."
            is FirebaseAuthUserCollisionException ->
                "Email sudah terdaftar. Silakan masuk dengan akun tersebut."
            is FirebaseAuthInvalidUserException ->
                "Akun dengan email ini tidak ditemukan atau dinonaktifkan."
            is FirebaseNetworkException ->
                "Tidak dapat terhubung ke internet. Periksa koneksi kamu lalu coba lagi."
            is FirebaseTooManyRequestsException ->
                "Terlalu banyak percobaan gagal. Silakan tunggu beberapa saat."
            else ->
                exception.localizedMessage ?: "Terjadi kesalahan saat autentikasi. Coba lagi."
        }
    }
}

private suspend fun <T> Task<T>.awaitResult(): T = suspendCancellableCoroutine { continuation ->
    addOnCompleteListener { task ->
        if (task.isCanceled) {
            continuation.cancel()
        } else if (task.isSuccessful) {
            @Suppress("UNCHECKED_CAST")
            continuation.resume(task.result as T)
        } else {
            continuation.resumeWithException(
                task.exception ?: IllegalStateException("Permintaan Firebase gagal.")
            )
        }
    }
}

private suspend fun Task<Void>.awaitCompletion() = suspendCancellableCoroutine { continuation ->
    addOnCompleteListener { task ->
        if (task.isCanceled) {
            continuation.cancel()
        } else if (task.isSuccessful) {
            continuation.resume(Unit)
        } else {
            continuation.resumeWithException(
                task.exception ?: IllegalStateException("Pembaruan profil Firebase gagal.")
            )
        }
    }
}
