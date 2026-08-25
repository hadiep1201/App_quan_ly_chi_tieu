package com.example.mymoneymate.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mymoneymate.R
import com.example.mymoneymate.ui.auth.model.AuthValidator
import com.example.mymoneymate.ui.auth.model.RegisterUiState
import com.example.mymoneymate.ui.theme.MyMoneyMateTheme
import com.example.mymoneymate.ui.theme.ScreenBackground

/**
 * Register screen (this feature's files only).
 *
 * Merge by copying this package (`ui.auth`) and `res/values/strings_auth.xml`.
 * Do not change MainActivity here — navigation is a shared merge point.
 *
 * TODO(backend): expose [state] from a ViewModel and implement [onRegister]
 * (create the account, then navigate into the app or back to login).
 *
 * Merge point: navigation Login ↔ Register / home do khung chung xử lý.
 */
@Composable
fun RegisterScreen(
    state: RegisterUiState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onToggleConfirmPasswordVisibility: () -> Unit,
    onRegister: () -> Unit,
    onGoToLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current
    var submitted by remember { mutableStateOf(false) }

    val nameError = if (submitted) registerNameError(state.name) else null
    val emailError = if (submitted) registerEmailError(state.email) else null
    val passwordError = if (submitted) registerPasswordError(state.password) else null
    val confirmError = if (submitted) {
        registerConfirmError(state.password, state.confirmPassword)
    } else {
        null
    }

    fun submit() {
        submitted = true
        focusManager.clearFocus()
        val valid = registerNameError(state.name) == null &&
            registerEmailError(state.email) == null &&
            registerPasswordError(state.password) == null &&
            registerConfirmError(state.password, state.confirmPassword) == null
        if (valid) {
            onRegister()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        AuthHeader(
            title = stringResource(R.string.auth_register_title),
            subtitle = stringResource(R.string.auth_register_subtitle)
        )
        Spacer(modifier = Modifier.height(24.dp))
        AuthCard {
            AuthTextField(
                label = stringResource(R.string.auth_label_name),
                value = state.name,
                onValueChange = onNameChange,
                hint = stringResource(R.string.auth_hint_name),
                error = nameError,
                enabled = !state.isLoading,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                ),
                leadingIcon = Icons.Outlined.Person
            )
            Spacer(modifier = Modifier.height(14.dp))
            AuthTextField(
                label = stringResource(R.string.auth_label_email),
                value = state.email,
                onValueChange = onEmailChange,
                hint = stringResource(R.string.auth_hint_email),
                error = emailError,
                enabled = !state.isLoading,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                ),
                leadingIcon = Icons.Outlined.Email
            )
            Spacer(modifier = Modifier.height(14.dp))
            AuthTextField(
                label = stringResource(R.string.auth_label_password),
                value = state.password,
                onValueChange = onPasswordChange,
                hint = stringResource(R.string.auth_hint_password),
                error = passwordError,
                enabled = !state.isLoading,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                ),
                leadingIcon = Icons.Outlined.Lock,
                isPassword = true,
                isPasswordVisible = state.isPasswordVisible,
                onTogglePasswordVisibility = onTogglePasswordVisibility
            )
            Spacer(modifier = Modifier.height(14.dp))
            AuthTextField(
                label = stringResource(R.string.auth_label_confirm_password),
                value = state.confirmPassword,
                onValueChange = onConfirmPasswordChange,
                hint = stringResource(R.string.auth_hint_confirm_password),
                error = confirmError,
                enabled = !state.isLoading,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { submit() }
                ),
                leadingIcon = Icons.Outlined.Lock,
                isPassword = true,
                isPasswordVisible = state.isConfirmPasswordVisible,
                onTogglePasswordVisibility = onToggleConfirmPasswordVisibility
            )
            if (!state.errorMessage.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(14.dp))
                AuthErrorBanner(message = state.errorMessage)
            }
            Spacer(modifier = Modifier.height(18.dp))
            AuthPrimaryButton(
                text = stringResource(R.string.auth_action_register),
                loadingText = stringResource(R.string.auth_action_registering),
                isLoading = state.isLoading,
                onClick = { submit() }
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        AuthFooterLink(
            prompt = stringResource(R.string.auth_has_account),
            action = stringResource(R.string.auth_go_login),
            enabled = !state.isLoading,
            onClick = onGoToLogin
        )
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun registerNameError(name: String): String? {
    return if (!AuthValidator.isNameValid(name)) {
        stringResource(R.string.auth_error_name_required)
    } else {
        null
    }
}

@Composable
private fun registerEmailError(email: String): String? {
    return when {
        email.trim().isEmpty() -> stringResource(R.string.auth_error_email_required)
        !AuthValidator.isEmailValid(email) -> stringResource(R.string.auth_error_email_invalid)
        else -> null
    }
}

@Composable
private fun registerPasswordError(password: String): String? {
    return when {
        password.isEmpty() -> stringResource(R.string.auth_error_password_required)
        !AuthValidator.isPasswordValid(password) -> stringResource(R.string.auth_error_password_short)
        else -> null
    }
}

@Composable
private fun registerConfirmError(password: String, confirmPassword: String): String? {
    return when {
        confirmPassword.isEmpty() -> stringResource(R.string.auth_error_confirm_required)
        !AuthValidator.doPasswordsMatch(password, confirmPassword) -> {
            stringResource(R.string.auth_error_password_mismatch)
        }
        else -> null
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun RegisterScreenPreview() {
    var state by remember { mutableStateOf(RegisterUiState()) }
    MyMoneyMateTheme {
        RegisterScreen(
            state = state,
            onNameChange = { state = state.copy(name = it, errorMessage = null) },
            onEmailChange = { state = state.copy(email = it, errorMessage = null) },
            onPasswordChange = { state = state.copy(password = it, errorMessage = null) },
            onConfirmPasswordChange = {
                state = state.copy(confirmPassword = it, errorMessage = null)
            },
            onTogglePasswordVisibility = {
                state = state.copy(isPasswordVisible = !state.isPasswordVisible)
            },
            onToggleConfirmPasswordVisibility = {
                state = state.copy(isConfirmPasswordVisible = !state.isConfirmPasswordVisible)
            },
            onRegister = {},
            onGoToLogin = {},
            modifier = Modifier.fillMaxSize()
        )
    }
}
