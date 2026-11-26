package com.semestalabs.semestauikit.ui.pages.login.typethree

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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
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
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun LoginTypeThreeScreen() {

    var emailValue by remember { mutableStateOf("") }
    var passwordValue by remember { mutableStateOf("") }

    SemestaUIKitTheme {
        Scaffold { innerPadding ->

            Column(
                modifier = Modifier
                    .fillMaxHeight()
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
                    .verticalScroll(rememberScrollState())
            ) {

                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 24.dp, top = 40.dp, end = 24.dp)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.toys_fan_24px),
                        contentDescription = "App Logo",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier
                            .size(32.dp)
                            .padding(end = 8.dp)
                    )
                    Text(
                        text = "Logoipsum",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(16.dp)
                ) {

                    Text(
                        text = "Let's Get Started",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .fillMaxWidth()
                    )

                    Text(
                        text = "Log in to unlock endless possibilities",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp)
                    )

                    Column {

                        OutlinedTextField(
                            value = emailValue,
                            onValueChange = { emailValue = it },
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
                            value = passwordValue,
                            onValueChange = { passwordValue = it },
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
                                onClick = {

                                }
                            ) {
                                Text(
                                    text = "Forgot Password?"
                                )
                            }
                        }

                        Button(
                            onClick = {

                            },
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


                        Row(
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            OutlinedIconButton(
                                onClick = {

                                },
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.outlineVariant
                                ),
                                colors = IconButtonDefaults.iconButtonColors(
                                    containerColor = Color.White
                                ),
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .size(56.dp)
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.google_g_logo_24px),
                                    contentDescription = "Google",
                                    tint = Color.Unspecified,
                                    modifier = Modifier
                                        .size(24.dp)
                                )

                            }

                            OutlinedIconButton(
                                onClick = {

                                },
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.outlineVariant
                                ),
                                colors = IconButtonDefaults.iconButtonColors(
                                    containerColor = Color(0xFF0866ff)
                                ),
                                modifier = Modifier.size(56.dp)
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.facebook_logo_revert_24px),
                                    contentDescription = "Facebook",
                                    tint = Color.Unspecified,
                                    modifier = Modifier
                                        .size(24.dp)
                                )

                            }

                            OutlinedIconButton(
                                onClick = {

                                },
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.outlineVariant
                                ),
                                colors = IconButtonDefaults.iconButtonColors(
                                    containerColor = Color.Black
                                ),
                                modifier = Modifier
                                    .padding(start = 16.dp)
                                    .size(56.dp)
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.apple_logo_black_24px),
                                    contentDescription = "Apple",
                                    tint = Color.White,
                                    modifier = Modifier
                                        .size(24.dp)
                                )

                            }
                        }
                    }


                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp)
                    ) {
                        Text(
                            text = "Don't have an account?",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        TextButton(
                            onClick = { }
                        ) {
                            Text(
                                text = "Sign Up"
                            )
                        }
                    }

                }
            }

        }
    }
}

@Preview
@Composable
private fun LoginTypeThreeScreenPreview() {
    SemestaUIKitTheme {
        LoginTypeThreeScreen()
    }
}