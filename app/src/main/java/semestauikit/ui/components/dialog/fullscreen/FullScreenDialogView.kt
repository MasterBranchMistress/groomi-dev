package com.semestalabs.semestauikit.ui.components.dialog.fullscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun FullScreenDialogView() {

    var isDialogOpen by remember { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        if (isDialogOpen) {
            FullScreenDialog {
                isDialogOpen = false
            }
        }

        OutlinedButton(
            onClick = {
                isDialogOpen = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Full Screen")
        }

    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FullScreenDialog(onDialogActionClick: () -> Unit) {

    val scrollState = rememberScrollState()

    BasicAlertDialog(
        onDismissRequest = { onDialogActionClick() },
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxHeight(),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = AlertDialogDefaults.TonalElevation
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .padding(start = 8.dp, top = 24.dp, end = 8.dp)
                        .height(56.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { onDialogActionClick() },
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = MaterialTheme.colorScheme.primary,
                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0f)
                        )
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.close_24px),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Text(
                        text = "Personal Information",
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.weight(1f)
                    )

                    TextButton(
                        onClick = { onDialogActionClick() },
                    ) {
                        Text(
                            text = "Save",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .verticalScroll(scrollState)
                        .padding(start = 24.dp, end = 24.dp)
                ) {
                    OutlinedTextField(
                        value = "John Doe",
                        onValueChange = { },
                        label = {
                            Text(text = "Full Name")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = "john.doe@website.com",
                        onValueChange = { },
                        label = {
                            Text(text = "Email")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = "8118881234",
                        onValueChange = { },
                        label = {
                            Text(text = "Phone Number")
                        },
                        prefix = {
                            Text(text = "+62")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = "Jakarta, Indonesia",
                        onValueChange = { },
                        label = {
                            Text(text = "Location")
                        },
                        trailingIcon = { Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.arrow_drop_down_24px),
                            contentDescription = null)
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = "Software Engineer",
                        onValueChange = { },
                        label = {
                            Text(text = "Job Position")
                        },
                        trailingIcon = { Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.arrow_drop_down_24px),
                            contentDescription = null)
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = "5 Years",
                        onValueChange = { },
                        label = {
                            Text(text = "Year of Experience")
                        },
                        trailingIcon = { Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.arrow_drop_down_24px),
                            contentDescription = null)
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = "5000",
                        onValueChange = {},
                        label = {
                            Text(text = "Salary / Month")
                        },
                        prefix = {
                            Text(text = "$")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )


                    OutlinedTextField(
                        value = "I am a software engineer with 5 years of experience focusing on " +
                                "mobile app development with wide range of mobile industries",
                        onValueChange = { },
                        label = {
                            Text(text = "Description")
                        },
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )


                }

            }
        }
    }
}


@Preview
@Composable
private fun FullScreenDialogPreview() {
    SemestaUIKitTheme {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                FullScreenDialogView()
            }
        }
    }
}