package com.dev.groomi.auth.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.dev.groomi.auth.viewmodel.AuthenticationUiState
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import semestauikit.ui.pages.login.typeone.LoginTypeOneScreen



@Composable
fun LoginScreen(
    onRegisterClick: () -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onForgotPasswordClick: () -> Unit,
    uiState: AuthenticationUiState,
    snackbarHostState: SnackbarHostState,


    ) {

    SemestaUIKitTheme {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(innerPadding)
            ) {

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.groomr_logo_vector),
                        contentDescription = "App Logo",
                        modifier = Modifier
                            .size(125.dp)
                            .align(Alignment.CenterHorizontally)
                    )
                    Text(
                        text = "Hi, Welcome Back!",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                    )

                    Text(
                        text = "Log in to stay connected and explore more",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 40.dp)
                    )

                    OutlinedTextField(
                        value = uiState.email,
                        onValueChange = onEmailChange,
                        label = {
                            Text(text = "Email")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.mail_24px),
                                contentDescription = "Email"
                            )
                        },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = uiState.password,
                        onValueChange = onPasswordChange,
                        visualTransformation = PasswordVisualTransformation(),
                        label = {
                            Text(text = "Password")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.key_24px),
                                contentDescription = "Email"
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = { }
                            ) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.visibility_24px),
                                    contentDescription = "Visible"
                                )
                            }
                        },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TextButton(
                            onClick = onForgotPasswordClick
                        ) {
                            Text(
                                text = "Forgot Password?"
                            )
                        }
                    }

                    Button(
                        onClick = onLoginClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                    ) {
                        Text(
                            text = "Log In"
                        )
                    }


                    Box(
                        contentAlignment = Alignment.Center
                    ) {
                        HorizontalDivider()
                        Text(
                            text = "or continue with",
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier
                                .background(color = MaterialTheme.colorScheme.surface)
                                .padding(horizontal = 16.dp, vertical = 24.dp)
                        )
                    }

                    OutlinedButton(
                        onClick = {

                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        ),
                        border = BorderStroke(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.google_g_logo_24px),
                            contentDescription = "Google",
                            tint = Color.Unspecified,
                            modifier = Modifier
                                .size(18.dp)
                        )

                        Text(
                            text = "Continue with Google",
                            modifier = Modifier.padding(start = 16.dp)
                        )
                    }


                    OutlinedButton(
                        onClick = {

                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        ),
                        border = BorderStroke(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.facebook_logo_24px),
                            contentDescription = "Facebook",
                            tint = Color.Unspecified,
                            modifier = Modifier
                                .size(18.dp)
                        )

                        Text(
                            text = "Continue with Facebook",
                            modifier = Modifier.padding(start = 16.dp)
                        )
                    }


                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                ) {
                    Text(
                        text = "Don't have an account?",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    TextButton(
                        onClick = onRegisterClick
                    ) {
                        Text(
                            text = "Create Account"
                        )
                    }
                }

            }
        }
    }
}


@Preview
@Composable
private fun LoginScreenPreview() {
    SemestaUIKitTheme {
        LoginScreen(
            onRegisterClick = {},
            onEmailChange = {},
            onPasswordChange = {},
            onLoginClick = {},
            snackbarHostState = SnackbarHostState(),
            uiState = AuthenticationUiState(),
            onForgotPasswordClick = {}
        )
    }
}