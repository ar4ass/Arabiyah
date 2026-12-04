package com.arabiyah.app.ui.screen.auth

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arabiyah.app.ui.components.ArabiyahPrimaryButton
import com.arabiyah.app.ui.components.ArabiyahTextField
import com.arabiyah.app.ui.theme.ArabiyahTheme
import com.arabiyah.app.viewmodel.AuthUiState

/**
 * Halaman Login menggunakan email dan kata sandi.
 */
@Composable
fun LoginScreen(
    uiState: AuthUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onNavigateToRegister: () -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current

    AuthScreenContainer(
        title = "Masuk ke Arabiyah",
        subtitle = "Lanjutkan belajar dasar Nahwu dan Sharaf.",
        generalError = uiState.generalError,
        switchPrompt = "Belum punya akun?",
        switchActionLabel = "Daftar Sekarang",
        onSwitchClick = onNavigateToRegister,
        modifier = modifier
    ) {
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
            placeholder = "Masukkan kata sandi",
            errorMessage = uiState.passwordError,
            isPassword = true,
            enabled = !uiState.isLoading,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    focusManager.clearFocus()
                    onLoginClick()
                }
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        ArabiyahPrimaryButton(
            text = if (uiState.isLoading) "Memproses..." else "Masuk",
            isLoading = uiState.isLoading,
            onClick = {
                focusManager.clearFocus()
                onLoginClick()
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    ArabiyahTheme {
        LoginScreen(
            uiState = AuthUiState(),
            onEmailChange = {},
            onPasswordChange = {},
            onLoginClick = {},
            onNavigateToRegister = {}
        )
    }
}
