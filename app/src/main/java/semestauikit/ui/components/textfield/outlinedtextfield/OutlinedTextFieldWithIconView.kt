package com.semestalabs.semestauikit.ui.components.textfield.outlinedtextfield

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun OutlinedTextFieldWithIconView() {

    var input by remember { mutableStateOf("") }

    OutlinedTextField(
        modifier = Modifier.fillMaxWidth(),
        value = input,
        onValueChange = {
            input = it
        },
        label = {
            Text(text = "Email")
        },
        leadingIcon = {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.mail_24px),
                contentDescription = "Email"
            )
        },
        trailingIcon = {
            if (input.isNotEmpty()) {
                IconButton(
                    onClick = { input = "" },
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0f)
                    )
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.close_24px),
                        contentDescription = "Close",
                        modifier = Modifier.size(20.dp)
                    )
                }
            } else {
                null
            }
        }
    )
}


@Preview
@Composable
private fun OutlinedTextFieldWithIconPreview() {
    SemestaUIKitTheme {
        Surface {
            OutlinedTextFieldWithIconView()
        }
    }
}