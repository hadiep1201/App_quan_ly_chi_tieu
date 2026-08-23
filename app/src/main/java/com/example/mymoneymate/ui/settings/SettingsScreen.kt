package com.example.mymoneymate.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.ExitToApp
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mymoneymate.R
import com.example.mymoneymate.ui.settings.model.SettingsUiState
import com.example.mymoneymate.ui.settings.model.UserProfile
import com.example.mymoneymate.ui.theme.BodyText
import com.example.mymoneymate.ui.theme.BorderGray
import com.example.mymoneymate.ui.theme.CardWhite
import com.example.mymoneymate.ui.theme.ForestGreen
import com.example.mymoneymate.ui.theme.LabelGray
import com.example.mymoneymate.ui.theme.MyMoneyMateTheme
import com.example.mymoneymate.ui.theme.ScreenBackground
import com.example.mymoneymate.ui.theme.SubtleGray

/**
 * Settings screen (this feature's files only).
 *
 * Merge by copying this package (`ui.settings`) and `res/values/strings_settings.xml`.
 * Do not change MainActivity here — navigation is a shared merge point.
 *
 * TODO(backend): expose this state from a ViewModel and implement the on* callbacks
 * (persist currency / notifications, open edit-profile and change-password, logout).
 *
 * Merge point: bottom nav / navigation do khung chung xử lý.
 */
@Composable
fun SettingsScreen(
    state: SettingsUiState,
    onBack: () -> Unit,
    onEditProfile: () -> Unit,
    onCurrencySelected: (String) -> Unit,
    onToggleNotifications: (Boolean) -> Unit,
    onChangePassword: () -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        SettingsHeader(onBack = onBack)

        Spacer(modifier = Modifier.height(12.dp))

        ProfileCard(
            profile = state.profile,
            onEditProfile = onEditProfile
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionCard(title = stringResource(R.string.settings_section_app)) {
            CurrencyRow(
                currencyCode = state.currencyCode,
                onCurrencySelected = onCurrencySelected
            )
            SectionDivider()
            SettingRow(
                icon = Icons.Outlined.Notifications,
                title = stringResource(R.string.settings_notifications),
                subtitle = stringResource(R.string.settings_notifications_subtitle),
                trailing = {
                    Switch(
                        checked = state.notificationsEnabled,
                        onCheckedChange = onToggleNotifications,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = CardWhite,
                            checkedTrackColor = ForestGreen
                        )
                    )
                }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        SectionCard(title = stringResource(R.string.settings_section_account)) {
            SettingRow(
                icon = Icons.Outlined.Edit,
                title = stringResource(R.string.settings_edit_name_email),
                onClick = onEditProfile
            )
            SectionDivider()
            SettingRow(
                icon = Icons.Outlined.Lock,
                title = stringResource(R.string.settings_change_password),
                onClick = onChangePassword
            )
            SectionDivider()
            SettingRow(
                icon = Icons.Outlined.ExitToApp,
                title = stringResource(R.string.settings_logout),
                onClick = onLogout
            )
        }
    }
}

@Composable
private fun SettingsHeader(onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Icon(
                imageVector = Icons.Outlined.ArrowBack,
                contentDescription = stringResource(R.string.settings_content_desc_back),
                tint = BodyText
            )
        }
        Text(
            text = stringResource(R.string.settings_title),
            color = ForestGreen,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun ProfileCard(
    profile: UserProfile,
    onEditProfile: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(CardWhite)
            .border(1.dp, BorderGray, shape)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(SubtleGray),
            contentAlignment = Alignment.Center
        ) {
            // TODO(backend): load profile.avatarUrl when image loading is available.
            Icon(
                imageVector = Icons.Outlined.Person,
                contentDescription = stringResource(R.string.settings_content_desc_avatar),
                tint = BodyText,
                modifier = Modifier.size(28.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = profile.name,
                color = BodyText,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = profile.email,
                color = LabelGray,
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.settings_edit_profile),
                color = ForestGreen,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.6.sp,
                modifier = Modifier.clickable(onClick = onEditProfile)
            )
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(CardWhite)
            .border(1.dp, BorderGray, shape)
    ) {
        Text(
            text = title,
            color = LabelGray,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.8.sp,
            modifier = Modifier
                .fillMaxWidth()
                .background(SubtleGray)
                .padding(horizontal = 14.dp, vertical = 10.dp)
        )
        content()
    }
}

@Composable
private fun CurrencyRow(
    currencyCode: String,
    onCurrencySelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        SettingRow(
            icon = Icons.Outlined.Payments,
            title = stringResource(R.string.settings_default_currency),
            subtitle = currencyLabel(currencyCode),
            onClick = { expanded = true }
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text(text = stringResource(R.string.settings_currency_usd)) },
                onClick = {
                    onCurrencySelected("USD")
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = { Text(text = stringResource(R.string.settings_currency_vnd)) },
                onClick = {
                    onCurrencySelected("VND")
                    expanded = false
                }
            )
        }
    }
}

@Composable
private fun SettingRow(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    onClick: (() -> Unit)? = null,
    trailing: @Composable (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) {
                    Modifier.clickable(onClick = onClick)
                } else {
                    Modifier
                }
            )
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = BodyText,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = BodyText,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
            if (subtitle != null) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    color = LabelGray,
                    fontSize = 13.sp
                )
            }
        }
        if (trailing != null) {
            trailing()
        } else if (onClick != null) {
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = stringResource(R.string.settings_content_desc_chevron),
                tint = LabelGray,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun SectionDivider() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 48.dp)
            .height(1.dp)
            .background(BorderGray)
    )
}

@Composable
private fun currencyLabel(code: String): String {
    return when (code) {
        "VND" -> stringResource(R.string.settings_currency_vnd)
        else -> stringResource(R.string.settings_currency_usd)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SettingsScreenPreview() {
    var state by remember { mutableStateOf(SettingsUiState()) }
    MyMoneyMateTheme {
        SettingsScreen(
            state = state,
            onBack = {},
            onEditProfile = {},
            onCurrencySelected = { code -> state = state.copy(currencyCode = code) },
            onToggleNotifications = { enabled ->
                state = state.copy(notificationsEnabled = enabled)
            },
            onChangePassword = {},
            onLogout = {},
            modifier = Modifier.fillMaxSize()
        )
    }
}
