package com.example.mymoneymate.ui.auth.model

/**
 * UI state for [com.example.mymoneymate.ui.auth.LoginScreen].
 *
 * TODO(backend): drive this from a ViewModel (input, loading, API error).
 */
data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
