package com.semestalabs.semestauikit.ui.components.button.icon

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun StandardIconButtonView() {

    IconButton(
        onClick = {  },
        colors = IconButtonDefaults.iconButtonColors(
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0f)
        )
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.call_24px),
            contentDescription = null,
            modifier = Modifier.size(20.dp)
        )
    }

}


@Preview
@Composable
private fun StandardIconButtonPreview() {
    SemestaUIKitTheme {
        Surface {
            StandardIconButtonView()
        }
    }
}