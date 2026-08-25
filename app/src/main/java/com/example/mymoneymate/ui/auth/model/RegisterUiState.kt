package com.example.mymoneymate.ui.auth.model

/**
 * UI state for [com.example.mymoneymate.ui.auth.RegisterScreen].
 *
 * TODO(backend): drive this from a ViewModel (input, loading, API error).
 */
data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
