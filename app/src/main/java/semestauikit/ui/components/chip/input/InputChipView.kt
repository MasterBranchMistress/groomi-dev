package com.semestalabs.semestauikit.ui.components.chip.input

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun InputChipView() {

    InputChip(
        selected = false,
        label = {
            Text(text = "John Doe")
        },
        onClick = {},
        avatar = {
            Image(
                painter = painterResource(R.drawable.sample_user_profile_01),
                contentDescription = "Profile",
                modifier = Modifier
                    .size(24.dp)
                    .clip(shape = CircleShape)
            )
        },
        trailingIcon = {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.close_24px),
                contentDescription = "Close",
                modifier = Modifier.size(AssistChipDefaults.IconSize)
            )
        }
    )
}


@Preview
@Composable
private fun InputChipPreview() {
    SemestaUIKitTheme {
        Surface {
            InputChipView()
        }
    }
}