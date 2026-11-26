package com.semestalabs.semestauikit.ui.components.tooltip.richtooltip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RichTooltip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RichTooltipView() {

    val shortTextTooltipPosition = TooltipDefaults.rememberRichTooltipPositionProvider()
    val shortTooltipState = rememberTooltipState(isPersistent = true)


    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "Press and hold settings icon button to show content on rich tooltip.",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )

        TooltipBox(
            positionProvider = shortTextTooltipPosition,
            tooltip = {
                RichTooltip(
                    title = {
                        Text(
                            text = "New settings available",
                            style = MaterialTheme.typography.titleSmall
                        )
                    },
                    action = {
                        TextButton(
                            onClick = { },
                            contentPadding = PaddingValues(vertical = 8.dp)
                        ) {
                            Text(
                                text = "Learn more",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                ) {
                    Text(
                        text = "Now you can adjust the uploaded image quality, and upgrade your " +
                                "available storage space.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = TextUnit(20f, TextUnitType.Sp),
                        fontWeight = FontWeight.W400
                    )
                }
            },
            state = shortTooltipState,
        ) {

            FilledTonalIconButton(
                onClick = { }
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.settings_24px),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}


@Preview
@Composable
private fun RichTooltipPreview() {
    SemestaUIKitTheme {
        Surface {
            RichTooltipView()
        }
    }
}