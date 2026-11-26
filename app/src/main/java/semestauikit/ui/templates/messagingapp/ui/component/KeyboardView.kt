package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme

@Composable
fun KeyboardView(
    modifier: Modifier = Modifier,
    onKeyClick: (String) -> Unit
    ) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            KeyboardTextButton(
                text = "1",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("1")
            }

            KeyboardTextButton(
                text = "2",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("2")
            }

            KeyboardTextButton(
                text = "3",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("3")
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            KeyboardTextButton(
                text = "4",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("4")
            }

            KeyboardTextButton(
                text = "5",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("5")
            }

            KeyboardTextButton(
                text = "6",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("6")
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            KeyboardTextButton(
                text = "7",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("7")
            }

            KeyboardTextButton(
                text = "8",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("8")
            }

            KeyboardTextButton(
                text = "9",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("9")
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            KeyboardTextButton(
                text = "",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) { }

            KeyboardTextButton(
                text = "0",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("0")
            }

            KeyboardTextButton(
                text = "⌫",
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                onKeyClick("")
            }


        }
    }
}


@Composable
fun KeyboardTextButton(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit) {

    ElevatedButton (
        onClick = { onClick() },
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@PreviewLightDark
@Composable
private fun KeyboardViewPreview() {
    SemestaMessagingAppTheme {
        Surface {
            KeyboardView {

            }
        }
    }
}