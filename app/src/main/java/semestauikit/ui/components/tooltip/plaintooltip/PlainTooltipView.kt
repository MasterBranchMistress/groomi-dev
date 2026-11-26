package com.semestalabs.semestauikit.ui.components.tooltip.plaintooltip

import androidx.compose.foundation.BasicTooltipBox
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberBasicTooltipState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun PlainTooltipView() {

    val shortTextTooltipPosition = TooltipDefaults.rememberPlainTooltipPositionProvider()
    val shortTooltipState = rememberBasicTooltipState(isPersistent = false)

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "Press and hold favorite icon button to show text on plain tooltip.",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )

        BasicTooltipBox(
            positionProvider = shortTextTooltipPosition,
            tooltip = {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .wrapContentSize()
                        .clip(RoundedCornerShape(4.dp))
                        .background(MaterialTheme.colorScheme.inverseSurface)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .heightIn(min = 24.dp)
                        .widthIn(max = 144.dp),

                ) {
                    Text(
                        text = "Save to favorites",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.inverseOnSurface
                    )
                }
            },
            state = shortTooltipState,
        ) {

            FilledTonalIconButton(
                onClick = {  }
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.favorite_24px),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

    }

}


@Preview
@Composable
private fun PlainTooltipPreview() {
    SemestaUIKitTheme {
        Surface {
            PlainTooltipView()
        }
    }
}