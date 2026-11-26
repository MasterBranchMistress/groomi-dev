package com.semestalabs.semestauikit.ui.components.card.bigimage

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.topappbar.small.SmallAppBarView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun BigImageCardScreen() {

    SemestaUIKitTheme {
        Scaffold(
            topBar = { SmallAppBarView("Big Image") },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {

                BigImageCardView()

            }
        }
    }


}

@Composable
fun BigImageCardView() {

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
        Image(
            painter = painterResource(R.drawable.sample_image_ocean),
            contentDescription = "Mountain",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(176.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "The Wonders of the Beach",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Enjoy the simple beauty of sand",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurface,
                fontStyle = FontStyle.Italic,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = "The beach is a place where time seems to slow down, and the worries of " +
                        "everyday life are swept away by the gentle rhythm of the waves.",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .align(Alignment.End)
                .padding(end = 16.dp, bottom = 16.dp)
        ) {


            OutlinedButton(
                onClick = { }
            ) {
                Text(
                    text = "Comment",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Button(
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
private fun BigImageCardPreview() {
    SemestaUIKitTheme {
        Surface {
            BigImageCardView()
        }
    }
}