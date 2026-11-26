package com.semestalabs.semestauikit.ui.components.card.textonly

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.topappbar.small.SmallAppBarView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun TextOnlyCardScreen() {

    SemestaUIKitTheme {
        Scaffold(
            topBar = { SmallAppBarView("Text Only") },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {

                TextOnlyCardView()

            }
        }
    }


}

@Composable
fun TextOnlyCardView() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(24.dp)) {

        // Elevated Card
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Elevated Card")
            ElevatedCard(
                onClick = {  }
            ) {
                CardContent()
            }
        }

        // Filled Card
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Filled Card")
            Card(
                onClick = {  }
            ) {
                CardContent()
            }
        }

        // Outlined Card
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Outlined Card")
            OutlinedCard(
                onClick = {  }
            ) {
                CardContent()
            }
        }
    }
}


@Composable
fun CardContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Discovering the Beauty of Mountain Peaks",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Mountains have captivated the human spirit for centuries, standing as " +
                        "symbols of strength, beauty, and resilience. Rising high above the " +
                        "landscape, each mountain holds its own story.",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        HorizontalDivider()

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .align(Alignment.End)
                .padding(start = 8.dp, end = 16.dp, bottom = 8.dp)
        ) {


            TextButton(
                onClick = { }
            ) {
                Text(
                    text = "Comment",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            TextButton(
                onClick = { }
            ) {
                Text(
                    text = "Read More",
                    style = MaterialTheme.typography.labelLarge
                )
            }


        }

    }
}

@Preview
@Composable
private fun TextOnlyCardPreview() {
    SemestaUIKitTheme {
        Surface {
            TextOnlyCardView()
        }
    }
}