package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen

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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.messagingapp.navigation.MainScreenNav
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.KeyboardView
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme
import com.semestalabs.semestauikit.utils.getOtpValue
import com.semestalabs.semestauikit.utils.onOtpValueChange
import com.semestalabs.semestauikit.utils.onOtpValueRemove

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OtpScreen(navHostController: NavHostController) {

    var otpValue by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(
                        onClick = { navHostController.popBackStack() }
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.arrow_back_24px),
                            contentDescription = "Arrow Back"
                        )
                    }
                },
                actions = {
                    TextButton(
                        onClick = { },
                    ) {
                        Text(
                            text = "Need Help?"
                        )
                    }
                }
            )
        },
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
                    .padding(24.dp)
            ) {
                Text(
                    text = "Enter Verification Code",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                )

                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        ) {
                            append("We have sent a message containing verification code to your phone number ")
                        }
                        withStyle(
                            style = SpanStyle(
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.Bold
                            )
                        ) {
                            append("+62 8118 7719 900")
                        }
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )


                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(top = 24.dp, bottom = 16.dp, start = 8.dp, end = 8.dp)
                    ) {

                        OutlinedTextField(
                            value = getOtpValue(otpValue, 0),
                            onValueChange = { },
                            readOnly = true,
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            maxLines = 1,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number,
                                imeAction = ImeAction.Next
                            ),
                            textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center),
                            modifier = Modifier
                                .size(56.dp)
                        )

                        OutlinedTextField(
                            value = getOtpValue(otpValue, 1),
                            onValueChange = { },
                            readOnly = true,
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            maxLines = 1,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number,
                                imeAction = ImeAction.Next
                            ),
                            textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center),
                            modifier = Modifier
                                .size(56.dp)
                        )

                        OutlinedTextField(
                            value = getOtpValue(otpValue, 2),
                            onValueChange = { },
                            readOnly = true,
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            maxLines = 1,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number,
                                imeAction = ImeAction.Next
                            ),
                            textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center),
                            modifier = Modifier
                                .size(56.dp)
                        )

                        OutlinedTextField(
                            value = getOtpValue(otpValue, 3),
                            onValueChange = { },
                            readOnly = true,
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            maxLines = 1,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number,
                                imeAction = ImeAction.Next
                            ),
                            textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center),
                            modifier = Modifier
                                .size(56.dp)
                        )

                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Text(
                        text = "Didn't receive the code? ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    TextButton(
                        onClick = { },
                    ) {
                        Text(
                            text = "Resend Code"
                        )
                    }
                }

            }

            Column(
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {

                KeyboardView(
                    modifier = Modifier
                        .padding(bottom = 24.dp)
                ) { digit ->
                    otpValue = if (digit.isNotEmpty()) {
                        onOtpValueChange(
                            otpValue = otpValue,
                            digit = digit,
                            otpMaxLength = 4
                        )
                    } else {
                        onOtpValueRemove(otpValue)
                    }

                    if (otpValue.length == 4) {
                        navHostController.navigate(MainScreenNav)
                    }
                }

            }

        }
    }
}

@PreviewLightDark
@Composable
private fun OtpScreenPreview() {
    SemestaMessagingAppTheme {
        OtpScreen(rememberNavController())
    }
}