package com.semestalabs.semestauikit.ui.components.bottomsheet.partial

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun PartialBottomSheetView() {

    var isBottomSheetOpen by remember { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        if (isBottomSheetOpen) {
            PartialBottomSheet {
                isBottomSheetOpen = false
            }
        }

        OutlinedButton(
            onClick = {
                isBottomSheetOpen = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Partial Bottom Sheet")
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PartialBottomSheet(onDismissRequest: () -> Unit) {

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false
    )

    ModalBottomSheet(
        modifier = Modifier
            .fillMaxHeight(),
        onDismissRequest = { onDismissRequest() },
        sheetState = sheetState
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {

            Column {
                Text(
                    text = "Mystic Reflections: Exploring the Serenity of Tranquil Lakes",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(top = 8.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.sample_user_profile_03),
                        contentDescription = "Writer",
                        modifier = Modifier
                            .clip(CircleShape)
                            .size(20.dp)
                    )

                    Text(
                        text = "Josep G. Levit • Feb 28, 2024 • World",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Normal,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Image(
                painter = painterResource(R.drawable.sample_image_lake),
                contentDescription = "Lake",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(232.dp)
                    .clip(RoundedCornerShape(16.dp)
                    )
            )

            Text(
                text = "Lakes have always been places of mystery and tranquility, offering a " +
                    "retreat from the busyness of daily life. Whether nestled between mountains or " +
                    "stretching across open landscapes, lakes mirror the world around them with " +
                    "pristine beauty, drawing people to their shores for reflection and adventure.\n" +
                    "\n" +
                    "Imagine a dawn visit to a calm lake: the water is a mirror, perfectly " +
                    "reflecting the sky’s first light and the surrounding trees. The stillness of " +
                    "the scene is interrupted only by the occasional ripple from a fish jumping or " +
                    "a breeze skimming the surface. Lakes have an unmatched ability to create a " +
                    "sense of peace; they connect us to nature, reminding us of the delicate " +
                    "balance of ecosystems that thrive within and around their waters.",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}


@Preview
@Composable
private fun PartialBottomSheetPreview() {

    SemestaUIKitTheme {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                PartialBottomSheetView()
            }
        }
    }
}