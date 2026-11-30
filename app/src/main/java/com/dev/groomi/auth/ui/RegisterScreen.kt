package com.dev.groomi.auth.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.dev.groomi.auth.viewmodel.RegisterUiState
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.buttons.GroomiButton
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.dev.groomi.shared.ui.components.inputs.text.GroomiInputFieldType
import com.dev.groomi.shared.ui.components.inputs.text.GroomiTextField
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun RegisterScreen(
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onFirstNameChange: (String) -> Unit,
    onLastNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPhoneNumberChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    uiState: RegisterUiState,
    snackbarHostState: SnackbarHostState
) {

    SemestaNewsAppTheme(false) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.surface,
            snackbarHost = {
                GroomiSnackbarHost(hostState = snackbarHostState)
            }


        ) { innerPadding ->
            GroomiScreenBackground()
            Column(
                modifier = Modifier
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.tertiary,
                                MaterialTheme.colorScheme.primary
                            ),
                            start = Offset(0f, Float.POSITIVE_INFINITY),
                            end = Offset(Float.POSITIVE_INFINITY, 0f)
                        )
                    )
                    .padding(innerPadding)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.verified_24px),
                            contentDescription = "App Logo",
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier
                                .size(26.dp)
                                .padding(end = 6.dp)
                        )
                        Text(
                            text = "Groomr.",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }



                    Text(
                        text = "Create an Account",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .fillMaxWidth()
                    )

                    Text(
                        text = "It only takes a few moments to get started.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    )
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    GroomiTextField(
                        value = uiState.firstName,
                        onValueChange = onFirstNameChange,
                        label = "First Name",
                        errorMessage = uiState.firstNameError,
                        leadingIcon = ImageVector.vectorResource(R.drawable.account_circle_24px),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    )
                    GroomiTextField(
                        value = uiState.lastName,
                        onValueChange = onLastNameChange,
                        label = "Last Name",
                        errorMessage = uiState.lastNameError,
                        leadingIcon = ImageVector.vectorResource(R.drawable.account_circle_24px),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                    )
                    GroomiTextField(
                        value = uiState.email,
                        onValueChange = onEmailChange,
                        label = "Email",
                        errorMessage = uiState.emailError,
                        leadingIcon = ImageVector.vectorResource(R.drawable.mail_24px),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                    )
                    GroomiTextField(
                        value = uiState.phoneNumber,
                        onValueChange = onPhoneNumberChange,
                        label = "Phone",
                        errorMessage = uiState.phoneNumberError,
                        leadingIcon = ImageVector.vectorResource(R.drawable.call_24px),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                    )
                    GroomiTextField(
                        value = uiState.password,
                        onValueChange = onPasswordChange,
                        label = "Password",
                        errorMessage = uiState.passwordError,
                        type = GroomiInputFieldType.PASSWORD
                    )
                    GroomiTextField(
                        value = uiState.confirmPassword,
                        onValueChange = onConfirmPasswordChange,
                        label = "Confirm Password",
                        errorMessage = uiState.passwordError,
                        type = GroomiInputFieldType.PASSWORD
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {

                        Text(
                            text = buildAnnotatedString {
                                withStyle(
                                    style = SpanStyle(
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                ) {
                                    append("By creating an account, you agree to our ")
                                }
                                withStyle(
                                    style = SpanStyle(
                                        color = MaterialTheme.colorScheme.tertiary,
                                        fontWeight = FontWeight.Bold
                                    )
                                ) {
                                    append("Terms of Service")
                                }
                                withStyle(
                                    style = SpanStyle(
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                ) {
                                    append(" and ")
                                }
                                withStyle(
                                    style = SpanStyle(
                                        color = MaterialTheme.colorScheme.tertiary,
                                        fontWeight = FontWeight.Bold
                                    )
                                ) {
                                    append("Privacy Policy")
                                }

                                withStyle(
                                    style = SpanStyle(
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                ) {
                                    append(".")
                                }
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                    }

                    GroomiButton(onRegisterClick, isLoading = uiState.isLoading, text = "Register")



                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = "Already have an account?",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        TextButton(
                            onClick = onLoginClick,
                        ) {
                            Text(
                                text = "Sign In"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RegisterScreenPreview() {
    RegisterScreen(
        uiState = RegisterUiState(),
        onLoginClick = {},
        onRegisterClick = {},
        onFirstNameChange = {},
        onLastNameChange = {},
        onEmailChange = {},
        onPhoneNumberChange = {},
        onPasswordChange = {},
        snackbarHostState = SnackbarHostState(),
        onConfirmPasswordChange = {}
    )
}