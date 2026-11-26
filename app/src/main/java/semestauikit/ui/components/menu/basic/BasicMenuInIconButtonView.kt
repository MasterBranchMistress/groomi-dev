package com.semestalabs.semestauikit.ui.components.menu.basic

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.components.list.oneline.OneLineIconItem
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun BasicMenuInIconButtonView() {

    val menuList = listOf(
        OneLineIconItem(
            title = "Preview",
            icon = R.drawable.visibility_24px
        ),
        OneLineIconItem(
            title = "Share",
            icon = R.drawable.person_add_24px
        ),
        OneLineIconItem(
            title = "Get Link",
            icon = R.drawable.link_24px
        ),
        OneLineIconItem(
            title = "Remove",
            icon = R.drawable.delete_24px
        )
    )

    var isExpanded by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf(menuList[0]) }


    Box {

        FilledTonalIconButton(
            onClick = { isExpanded = !isExpanded }
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.more_vert_24px),
                contentDescription = "More",
                modifier = Modifier.size(20.dp)
            )
        }


        DropdownMenu(
            expanded = isExpanded,
            onDismissRequest = { isExpanded = !isExpanded}
        ) {

            menuList.forEach {item ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = item.title,
                            color = MaterialTheme.colorScheme.onSurface,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Normal,
                            modifier = Modifier.widthIn(min = 112.dp, max = 280.dp)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = ImageVector.vectorResource(item.icon),
                            contentDescription = item.title,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    onClick = {
                        selectedItem = item
                        isExpanded = false
                    }
                )
            }

        }


    }

}


@Preview
@Composable
private fun BasicMenuInIconButtonPreview() {
    SemestaUIKitTheme {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                BasicMenuInIconButtonView()
            }
        }
    }
}
