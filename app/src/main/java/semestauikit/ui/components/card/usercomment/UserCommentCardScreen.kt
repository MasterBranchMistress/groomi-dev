package com.semestalabs.semestauikit.ui.components.card.usercomment

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.topappbar.small.SmallAppBarView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun UserCommentCardScreen() {

    SemestaUIKitTheme {
        Scaffold(
            topBar = { SmallAppBarView("User Comment") },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {

                UserCommentCardView()

            }
        }
    }


}

@Composable
fun UserCommentCardView() {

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

    Column {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 72.dp)
                .padding(16.dp)

        ) {
            Image(
                painter = painterResource(R.drawable.sample_user_profile_06),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape),
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 16.dp)
            ) {
                Text(
                    text = "Casey Brown",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )

                Text(
                    text = "10 min ago",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1

                )

            }

            FilledTonalIconButton(
                onClick = {  }
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.favorite_24px),
                    contentDescription = "Call",
                    modifier = Modifier.size(20.dp)
                )
            }

        }

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "The beach at sunset is pure magic",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Loved this! The beach at sunset is pure magic. Great reminder to take " +
                        "time to unwind and appreciate the simple things...",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

    }
}

@Preview
@Composable
private fun UserCommentCardPreview() {
    SemestaUIKitTheme {
        Surface {
            UserCommentCardView()
        }
    }
}