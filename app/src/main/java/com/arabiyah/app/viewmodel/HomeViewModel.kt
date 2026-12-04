package com.arabiyah.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.arabiyah.app.data.model.LearningSummary
import com.arabiyah.app.data.model.MaterialCategory
import com.arabiyah.app.data.repository.AuthRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * State tampilan untuk halaman Beranda.
 */
data class HomeUiState(
    val userName: String = "Pelajar",
    val learningSummary: LearningSummary = LearningSummary(),
    val categories: List<MaterialCategory> = MaterialCategory.entries
)

/**
 * ViewModel halaman Beranda.
 * Mengambil informasi pengguna aktif dari AuthRepository dan menyiapkan ringkasan belajar.
 * Pada Tahap 5 dan 6, data progress dan materi terakhir akan disinkronkan ke Cloud Firestore.
 */
class HomeViewModel(
    authRepository: AuthRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = authRepository.currentUser
        .map { user ->
            val displayName = when {
                user == null -> "Pelajar"
                user.name.isNotBlank() -> user.name
                user.email.isNotBlank() -> user.email.substringBefore("@")
                else -> "Pelajar"
            }
            HomeUiState(userName = displayName)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState()
        )

    companion object {
        fun provideFactory(authRepository: AuthRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
                        return HomeViewModel(authRepository) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
                }
            }
        }
    }
}
