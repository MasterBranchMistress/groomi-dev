package com.semestalabs.semestauikit.ui.pages.otp.typeone

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.pages.otp.component.Keyboard
import com.semestalabs.semestauikit.ui.pages.success.RoundedStarShape
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import com.semestalabs.semestauikit.utils.getOtpValue
import com.semestalabs.semestauikit.utils.onOtpValueChange
import com.semestalabs.semestauikit.utils.onOtpValueRemove


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OtpTypeOneScreen() {

    var otpValue by remember { mutableStateOf("") }


    SemestaUIKitTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { },
                    navigationIcon = {
                        IconButton(
                            onClick = { }
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.arrow_back_24px),
                                contentDescription = "Arrow Back"
                            )
                        }
                    }
                )
            },
            containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .background(color = MaterialTheme.colorScheme.surfaceContainerHigh)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                        )
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedStarShape(
                                    sides = 12,
                                    curve = 0.06,
                                )
                            )
                            .padding(12.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.mark_email_unread_24px),
                            contentDescription = "OTP",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .size(80.dp)
                                .padding(12.dp)
                        )
                    }
                    Text(
                        text = "Verify Your Account",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    )

                    Text(
                        text = buildAnnotatedString {
                            withStyle(
                                style = SpanStyle(
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            ) {
                                append("Enter the code we sent to ")
                            }
                            withStyle(
                                style = SpanStyle(
                                    color = MaterialTheme.colorScheme.tertiary,
                                    fontWeight = FontWeight.Bold
                                )
                            ) {
                                append("+62 7889 1289 242")
                            }
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                    )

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
                                .weight(1f)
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
                                .weight(1f)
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
                                .weight(1f)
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
                                .weight(1f)
                        )

                        OutlinedTextField(
                            value = getOtpValue(otpValue, 4),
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
                                .weight(1f)
                        )

                        OutlinedTextField(
                            value = getOtpValue(otpValue, 5),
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
                                .weight(1f)
                        )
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

                    Button(
                        onClick = { },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                    ) {
                        Text(text = "Verify Account")
                    }

                }

                Keyboard(
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 24.dp)
                ) { digit ->
                    otpValue = if (digit.isNotEmpty()) {
                        onOtpValueChange(otpValue, digit)
                    } else {
                        onOtpValueRemove(otpValue)
                    }
                }


            }
        }
    }
}

@Preview
@Composable
private fun OtpTypeOneScreenPreview() {
    SemestaUIKitTheme {
        OtpTypeOneScreen()
    }
}
