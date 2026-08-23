package com.example.mymoneymate.ui.settings.model

/**
 * UI state for [com.example.mymoneymate.ui.settings.SettingsScreen].
 *
 * TODO(backend): drive this from a ViewModel (profile, persisted currency, notification prefs).
 */
data class SettingsUiState(
    val profile: UserProfile = UserProfile(
        name = "Alex Carter",
        email = "alex.carter@example.com"
    ),
    val currencyCode: String = "USD",
    val notificationsEnabled: Boolean = true
)
