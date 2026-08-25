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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mymoneymate.R
import com.example.mymoneymate.ui.auth.model.AuthValidator
import com.example.mymoneymate.ui.auth.model.LoginUiState
import com.example.mymoneymate.ui.theme.MyMoneyMateTheme
import com.example.mymoneymate.ui.theme.ScreenBackground

/**
 * Login screen (this feature's files only).
 *
 * Merge by copying this package (`ui.auth`) and `res/values/strings_auth.xml`.
 * Do not change MainActivity here — navigation is a shared merge point.
 *
 * TODO(backend): expose [state] from a ViewModel and implement [onLogin]
 * (authenticate email/password, then navigate into the app).
 *
 * Merge point: navigation Login ↔ Register / home do khung chung xử lý.
 */
@Composable
fun LoginScreen(
    state: LoginUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onLogin: () -> Unit,
    onGoToRegister: () -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current
    var submitted by remember { mutableStateOf(false) }

    val emailError = if (submitted) loginEmailError(state.email) else null
    val passwordError = if (submitted) loginPasswordError(state.password) else null

    fun submit() {
        submitted = true
        focusManager.clearFocus()
        if (loginEmailError(state.email) == null && loginPasswordError(state.password) == null) {
            onLogin()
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
        Spacer(modifier = Modifier.height(24.dp))
        AuthHeader(
            title = stringResource(R.string.auth_login_title),
            subtitle = stringResource(R.string.auth_login_subtitle)
        )
        Spacer(modifier = Modifier.height(28.dp))
        AuthCard {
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
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { submit() }
                ),
                leadingIcon = Icons.Outlined.Lock,
                isPassword = true,
                isPasswordVisible = state.isPasswordVisible,
                onTogglePasswordVisibility = onTogglePasswordVisibility
            )
            if (!state.errorMessage.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(14.dp))
                AuthErrorBanner(message = state.errorMessage)
            }
            Spacer(modifier = Modifier.height(18.dp))
            AuthPrimaryButton(
                text = stringResource(R.string.auth_action_login),
                loadingText = stringResource(R.string.auth_action_logging_in),
                isLoading = state.isLoading,
                onClick = { submit() }
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        AuthFooterLink(
            prompt = stringResource(R.string.auth_no_account),
            action = stringResource(R.string.auth_go_register),
            enabled = !state.isLoading,
            onClick = onGoToRegister
        )
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun loginEmailError(email: String): String? {
    return when {
        email.trim().isEmpty() -> stringResource(R.string.auth_error_email_required)
        !AuthValidator.isEmailValid(email) -> stringResource(R.string.auth_error_email_invalid)
        else -> null
    }
}

@Composable
private fun loginPasswordError(password: String): String? {
    return when {
        password.isEmpty() -> stringResource(R.string.auth_error_password_required)
        !AuthValidator.isPasswordValid(password) -> stringResource(R.string.auth_error_password_short)
        else -> null
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun LoginScreenPreview() {
    var state by remember { mutableStateOf(LoginUiState()) }
    MyMoneyMateTheme {
        LoginScreen(
            state = state,
            onEmailChange = { state = state.copy(email = it, errorMessage = null) },
            onPasswordChange = { state = state.copy(password = it, errorMessage = null) },
            onTogglePasswordVisibility = {
                state = state.copy(isPasswordVisible = !state.isPasswordVisible)
            },
            onLogin = {},
            onGoToRegister = {},
            modifier = Modifier.fillMaxSize()
        )
    }
}
