package com.semestalabs.semestauikit.ui.components.button.elevated

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun ElevatedButtonWithIconView() {

    ElevatedButton(
        onClick = {},
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(
                    R.drawable.send_24px),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )

            Text(
                text = "Send",
                style = MaterialTheme.typography.labelLarge
                )
        }
    }

}


@Preview
@Composable
private fun ElevatedButtonWithIconPreview() {
    SemestaUIKitTheme {
        Surface {
            ElevatedButtonWithIconView()
        }
    }
}