package com.dev.groomi.user.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddBusiness
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dev.groomi.R
import com.dev.groomi.auth.ui.modals.DeleteAccountDialog
import com.dev.groomi.auth.viewmodel.DeleteAccountUiState
import com.dev.groomi.business.ui.components.modals.CreateBusinessDialog
import com.dev.groomi.business.ui.components.modals.DeleteBusinessDialog
import com.dev.groomi.business.viewmodel.AllBusinessesUiState
import com.dev.groomi.business.viewmodel.CreateBusinessUiState
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.feature.viewmodel.UpdateUserUiState
import com.dev.groomi.shared.enums.ThemePreference
import com.dev.groomi.shared.enums.isDarkTheme
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.dev.groomi.shared.ui.components.misc.ContactSupportScreen
import com.dev.groomi.shared.ui.components.misc.FAQContent
import com.dev.groomi.shared.ui.components.misc.TOSContent
import com.dev.groomi.user.menu.MenuSettingId
import com.dev.groomi.user.menu.SingleLineMenu
import com.dev.groomi.user.menu.accountMenu
import com.dev.groomi.user.menu.applicationMenu
import com.dev.groomi.user.menu.othersMenu
import com.dev.groomi.user.ui.setting_components.content.AppearanceContent
import com.dev.groomi.user.ui.setting_components.content.BusinessListContent
import com.dev.groomi.user.ui.setting_components.content.NotificationsPreferencesContent
import com.dev.groomi.user.ui.setting_components.content.PasswordSecurityContent
import com.dev.groomi.user.ui.setting_components.content.PersonalInformationContent
import com.dev.groomi.user.ui.setting_components.modals.ChangePasswordDialog
import com.dev.groomi.user.ui.setting_components.modals.UpdateProfileDialog
import com.dev.groomi.user.viewmodel.ChangePasswordUiState
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import java.util.UUID


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserSettingsScreen(
    dashboardUiState: DashboardUiState,
    allBusinessesUiState: AllBusinessesUiState,
    updateUserUiState: UpdateUserUiState,
    createBusinessUiState: CreateBusinessUiState,
    deleteAccountUiState: DeleteAccountUiState,
    changePasswordUiState: ChangePasswordUiState,
    onEditPersonalInformation: () -> Unit,
    onBusinessClick: (UUID) -> Unit,
    onFirstNameChange: (String) -> Unit,
    onLastNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPhoneNumberChange: (String?) -> Unit,
    onChangePhotoUrl: (String?) -> Unit,
    onDismissUpdateProfileDialog: () -> Unit,
    onUpdateProfile: () -> Unit,
    onDismissCreateBusinessDialog: () -> Unit,
    onCreateBusinessNameChange: (String) -> Unit,
    onCreateBusinessEmailChange: (String) -> Unit,
    onCreateBusinessPhoneNumberChange: (String?) -> Unit,
    onCreateBusinessAddressLine1Change: (String?) -> Unit,
    onCreateBusinessAddressLine2Change: (String?) -> Unit,
    onCreateBusinessCityChange: (String?) -> Unit,
    onCreateBusinessPostalCodeChange: (String?) -> Unit,
    onCreateBusinessStateChange: (String?) -> Unit,
    onCreateBusinessCountryChange: (String?) -> Unit,
    onCreateBusinessLogoChange: (String?) -> Unit,
    onCreateNewBusiness: () -> Unit,
    onOpenDeleteAccountDialog: () -> Unit,
    onOpenChangePasswordDialog: () -> Unit,
    onOpenCreateBusinessDialog: () -> Unit,
    onDismissDeleteAccountDialog: () -> Unit,
    onDismissChangePasswordDialog: () -> Unit,
    onUpdatePassword: () -> Unit,
    onDeleteAccount: () -> Unit,
    onCurrentPasswordChange: (String) -> Unit,
    onNewPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onThemeSelected: (ThemePreference) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    val verified = dashboardUiState.emailVerified

    var expandedMenu by remember {
        mutableStateOf<MenuSettingId?>(null)
    }

    SemestaNewsAppTheme(darkTheme = dashboardUiState.themePreference.isDarkTheme()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            snackbarHost = {
                GroomiSnackbarHost(
                    hostState = snackbarHostState
                )
            },
            containerColor = MaterialTheme.colorScheme.surface
        ) { _ ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.surface)
                ) {

                    // Profile Header
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {

                        AsyncImage(
                            model = dashboardUiState.photoUrl,
                            contentDescription = "User Profile Photo",
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "${dashboardUiState.firstName} ${dashboardUiState.lastName}",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = dashboardUiState.email,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier
                                .border(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.outline,
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .padding(
                                    horizontal = 10.dp,
                                    vertical = 8.dp
                                )
                        ) {
                            if (verified) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(
                                        R.drawable.verified_24px
                                    ),
                                    contentDescription = "Verified",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )

                                Text(
                                    text = "Verified",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            } else {
                                Icon(
                                    imageVector = ImageVector.vectorResource(
                                        R.drawable.help_24px
                                    ),
                                    contentDescription = "Unverified",
                                    tint = Color.Gray,
                                    modifier = Modifier.size(18.dp)
                                )

                                Text(
                                    text = "Unverified",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    // Settings Menus
                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        item {
                            MenuTitle("Account Settings")
                        }

                        items(accountMenu) { setting ->

                            SingleLineMenu(
                                menu = setting,
                                isExpanded = expandedMenu == setting.id,
                                onClick = {
                                    expandedMenu =
                                        if (expandedMenu == setting.id) null
                                        else setting.id
                                }
                            ) {
                                when (setting.id) {

                                    MenuSettingId.PERSONAL_INFORMATION -> {
                                        PersonalInformationContent(
                                            dashboardUiState,
                                            onEditPersonalInformation
                                        )
                                    }

                                    MenuSettingId.BUSINESS_SETTINGS -> {
                                        BusinessListContent(
                                            allBusinessesUiState,
                                            onBusinessClick = onBusinessClick,
                                            onCreateBusiness = onOpenCreateBusinessDialog
                                        )
                                    }

                                    MenuSettingId.PASSWORD_SECURITY -> {
                                        PasswordSecurityContent(
                                            onResetPassword = onOpenChangePasswordDialog,
                                            onDeleteAccount = onOpenDeleteAccountDialog
                                        )
                                    }

                                    MenuSettingId.NOTIFICATIONS -> {
                                        NotificationsPreferencesContent()
                                    }

                                    else -> {}
                                }
                            }
                        }

                        item {
                            MenuTitle("App Settings")
                        }

                        items(applicationMenu) { menu ->
                            SingleLineMenu(
                                menu = menu,
                                isExpanded = expandedMenu == menu.id,
                                onClick = {
                                    expandedMenu =
                                        if (expandedMenu == menu.id) null
                                        else menu.id
                                }
                            ){
                                when(menu.id){
                                    MenuSettingId.APPEARANCE -> {
                                        AppearanceContent(
                                            onThemeSelected = onThemeSelected,
                                            dashboardUiState = dashboardUiState,
                                        )
                                    }

                                    else -> {}
                                }
                            }
                        }

                        item {
                            MenuTitle("Others")
                        }

                        items(othersMenu) { menu ->
                            SingleLineMenu(
                                menu = menu,
                                isExpanded = expandedMenu == menu.id,
                                onClick = {
                                    expandedMenu =
                                        if (expandedMenu == menu.id) null
                                        else menu.id
                                }
                            ){
                                when(menu.id){
                                    MenuSettingId.FAQ -> {
                                        FAQContent()
                                    }

                                    MenuSettingId.TERMS_OF_SERVICE -> {
                                        TOSContent()
                                    }

                                    MenuSettingId.CONTACT_SUPPORT -> {
                                        ContactSupportScreen()
                                    }
                                    else -> {}
                                }
                            }
                        }
                    }
                }

                // Edit Profile Dialog
                if (updateUserUiState.updateUserDialogIsOpen) {
                    UpdateProfileDialog(
                        updateProfileUiState = updateUserUiState,
                        isLoading = updateUserUiState.isLoading,
                        onDismiss = onDismissUpdateProfileDialog,
                        onFirstNameChange = onFirstNameChange,
                        onLastNameChange = onLastNameChange,
                        onEmailChange = onEmailChange,
                        onPhoneNumberChange = onPhoneNumberChange,
                        onChangePhoto = onChangePhotoUrl,
                        onSave = onUpdateProfile
                    )
                }
                if (createBusinessUiState.createBusinessDialogIsOpen) {
                    CreateBusinessDialog(
                        uiState = createBusinessUiState,
                        onDismiss = onDismissCreateBusinessDialog,
                        onNameChange = onCreateBusinessNameChange,
                        onEmailChange = onCreateBusinessEmailChange,
                        onPhoneNumberChange = onCreateBusinessPhoneNumberChange,
                        onAddressLine1Change = onCreateBusinessAddressLine1Change,
                        onAddressLine2Change = onCreateBusinessAddressLine2Change,
                        onCityChange = onCreateBusinessCityChange,
                        onStateChange = onCreateBusinessStateChange,
                        onPostalCodeChange = onCreateBusinessPostalCodeChange,
                        onCountryChange = onCreateBusinessCountryChange,
                        onBusinessLogoChange = onCreateBusinessLogoChange,
                        onSave = onCreateNewBusiness
                    )
                }
                if (deleteAccountUiState.deleteAccountDialogIsOpen) {
                    DeleteAccountDialog(
                        uiState = deleteAccountUiState,
                        onDismiss = onDismissDeleteAccountDialog,
                        onDelete = onDeleteAccount
                    )
                }
                if(changePasswordUiState.changePasswordDialogIsOpen){
                    ChangePasswordDialog(
                        uiState = changePasswordUiState,
                        onDismiss = onDismissChangePasswordDialog,
                        onCurrentPasswordChange = onCurrentPasswordChange,
                        onNewPasswordChange = onNewPasswordChange,
                        onConfirmPasswordChange = onConfirmPasswordChange,
                        onUpdatePassword = onUpdatePassword
                    )
                }
            }
        }
    }
}

@Composable
private fun MenuTitle(title: String) {
    Text(
        text = title.uppercase(),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(
            start = 16.dp,
            top = 20.dp,
            bottom = 8.dp,
            end = 16.dp
        )
    )
}
