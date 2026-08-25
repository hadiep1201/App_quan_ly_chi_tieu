package com.example.mymoneymate.ui.auth.model

object AuthValidator {
    fun isEmailValid(email: String): Boolean {
        val trimmed = email.trim()
        val atIndex = trimmed.indexOf('@')
        if (atIndex <= 0 || atIndex == trimmed.lastIndex) return false
        val domain = trimmed.substring(atIndex + 1)
        val dotIndex = domain.indexOf('.')
        return dotIndex > 0 && dotIndex < domain.lastIndex
    }

    fun isPasswordValid(password: String): Boolean = password.length >= 6

    fun isNameValid(name: String): Boolean = name.trim().isNotEmpty()

    fun doPasswordsMatch(password: String, confirmPassword: String): Boolean =
        password.isNotEmpty() && password == confirmPassword
}
