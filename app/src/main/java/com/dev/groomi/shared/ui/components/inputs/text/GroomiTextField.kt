
package com.dev.groomi.shared.ui.components.inputs.text

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.dev.groomi.ui.theme.*

@Composable
fun GroomiTextField(
    value: String?,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    type: GroomiInputFieldType = GroomiInputFieldType.DEFAULT,
    errorMessage: String? = null,
    leadingIcon: ImageVector? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    isLoading: Boolean =  false
) {
    var passwordVisible by remember {
        mutableStateOf(false)
    }

    if (value != null) {
        OutlinedTextField(
            enabled = !isLoading,
            value = value,
            onValueChange = onValueChange,
            label = {
                Text("$label*")
            },
            leadingIcon = leadingIcon?.let {
                {
                    Icon(
                        imageVector = it,
                        contentDescription = label
                    )
                }
            },
            trailingIcon = if (type == GroomiInputFieldType.PASSWORD) {
                {
                    IconButton(
                        onClick = {
                            passwordVisible = !passwordVisible
                        }
                    ) {
                        Icon(
                            imageVector = if (passwordVisible)
                                Icons.Default.Visibility
                            else
                                Icons.Default.VisibilityOff,
                            contentDescription = if (passwordVisible)
                                "Hide password"
                            else
                                "Show password"
                        )
                    }
                }
            } else null,
            supportingText = {
                errorMessage?.let {
                    Text(
                        text = it,
                        color = Error
                    )
                }
            },
            visualTransformation = if (
                type == GroomiInputFieldType.PASSWORD && !passwordVisible
            ) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = keyboardOptions,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedLabelColor = CarbonBlack,
                focusedLabelColor = RoyalOrchid,
                unfocusedBorderColor = if (errorMessage != null) Error else CarbonBlack,
                focusedBorderColor = if (errorMessage != null) Error else RoyalOrchid,
                cursorColor = CarbonBlack,
                unfocusedSupportingTextColor = CarbonBlack,
                focusedSupportingTextColor = Amethyst,
                errorBorderColor = Error,
                errorLabelColor = Error,
                errorSupportingTextColor = Error
            ),
            modifier = modifier
                .fillMaxWidth(),
            isError = errorMessage != null,
            singleLine = true
        )
    }
}
