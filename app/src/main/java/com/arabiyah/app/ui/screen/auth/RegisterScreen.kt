package com.arabiyah.app.ui.screen.auth

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arabiyah.app.ui.components.ArabiyahPrimaryButton
import com.arabiyah.app.ui.components.ArabiyahTextField
import com.arabiyah.app.ui.theme.ArabiyahTheme
import com.arabiyah.app.viewmodel.AuthUiState

/**
 * Halaman Registrasi menggunakan nama lengkap, email, dan kata sandi.
 */
@Composable
fun RegisterScreen(
    uiState: AuthUiState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onRegisterClick: () -> Unit,
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current

    AuthScreenContainer(
        title = "Buat Akun Arabiyah",
        subtitle = "Simpan progress belajar Nahwu dan Sharaf kamu.",
        generalError = uiState.generalError,
        switchPrompt = "Sudah punya akun?",
        switchActionLabel = "Masuk",
        onSwitchClick = onNavigateToLogin,
        modifier = modifier
    ) {
        ArabiyahTextField(
            value = uiState.name,
            onValueChange = onNameChange,
            label = "Nama Lengkap",
            placeholder = "Masukkan nama kamu",
            errorMessage = uiState.nameError,
            enabled = !uiState.isLoading,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Next
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArabiyahTextField(
            value = uiState.email,
            onValueChange = onEmailChange,
            label = "Email",
            placeholder = "nama@email.com",
            errorMessage = uiState.emailError,
            enabled = !uiState.isLoading,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArabiyahTextField(
            value = uiState.password,
            onValueChange = onPasswordChange,
            label = "Kata Sandi",
            placeholder = "Minimal 6 karakter",
            errorMessage = uiState.passwordError,
            isPassword = true,
            enabled = !uiState.isLoading,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Next
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArabiyahTextField(
            value = uiState.confirmPassword,
            onValueChange = onConfirmPasswordChange,
            label = "Konfirmasi Kata Sandi",
            placeholder = "Ulangi kata sandi",
            errorMessage = uiState.confirmPasswordError,
            isPassword = true,
            enabled = !uiState.isLoading,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    focusManager.clearFocus()
                    onRegisterClick()
                }
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        ArabiyahPrimaryButton(
            text = if (uiState.isLoading) "Mendaftarkan..." else "Daftar",
            isLoading = uiState.isLoading,
            onClick = {
                focusManager.clearFocus()
                onRegisterClick()
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RegisterScreenPreview() {
    ArabiyahTheme {
        RegisterScreen(
            uiState = AuthUiState(),
            onNameChange = {},
            onEmailChange = {},
            onPasswordChange = {},
            onConfirmPasswordChange = {},
            onRegisterClick = {},
            onNavigateToLogin = {}
        )
    }
}
