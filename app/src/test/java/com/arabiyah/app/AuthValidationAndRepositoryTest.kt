package com.arabiyah.app

import com.arabiyah.app.data.repository.AuthResult
import com.arabiyah.app.data.repository.LocalPreviewAuthRepository
import com.arabiyah.app.viewmodel.AuthValidator
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthValidationAndRepositoryTest {

    @Test
    fun validateName_rejectsBlankAndShortNames() {
        assertNotNull(AuthValidator.validateName(""))
        assertNotNull(AuthValidator.validateName("A"))
        assertNull(AuthValidator.validateName("Ahmad"))
    }

    @Test
    fun validateEmail_checksFormatProperly() {
        assertNotNull(AuthValidator.validateEmail(""))
        assertNotNull(AuthValidator.validateEmail("bukan-email"))
        assertNull(AuthValidator.validateEmail("mahasiswa@kampus.ac.id"))
    }

    @Test
    fun validatePassword_requiresMinimumSixCharacters() {
        assertNotNull(AuthValidator.validatePassword(""))
        assertNotNull(AuthValidator.validatePassword("12345"))
        assertNull(AuthValidator.validatePassword("123456"))
    }

    @Test
    fun validateConfirmPassword_mustMatchPassword() {
        assertNotNull(AuthValidator.validateConfirmPassword("123456", ""))
        assertNotNull(AuthValidator.validateConfirmPassword("123456", "654321"))
        assertNull(AuthValidator.validateConfirmPassword("123456", "123456"))
    }

    @Test
    fun localPreviewRepository_registerLogoutAndLoginFlowWorks() = runBlocking {
        val repository = LocalPreviewAuthRepository()

        val registerResult = repository.register("Fulan", "fulan@example.com", "rahasia1")
        assertTrue(registerResult is AuthResult.Success)
        assertEquals("Fulan", repository.currentUser.value?.name)

        repository.logout()
        assertNull(repository.currentUser.value)

        val wrongPassword = repository.login("fulan@example.com", "salah123")
        assertTrue(wrongPassword is AuthResult.Error)

        val validLogin = repository.login("fulan@example.com", "rahasia1")
        assertTrue(validLogin is AuthResult.Success)
        assertEquals("fulan@example.com", repository.currentUser.value?.email)
    }
}
