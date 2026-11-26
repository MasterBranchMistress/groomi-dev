package com.semestalabs.semestauikit.ui.templates.eduapp.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.eduapp.data.courses
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme


@Composable
fun ProductBottomAppBar(
    modifier: Modifier = Modifier,
    price: Float,
    onButtonClicked: () -> Unit
) {
    BottomAppBar(
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Course Price",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Normal
            )

            Text(
                text = "$$price",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }

        Button(
            onClick = {
                onButtonClicked()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary
            )
        ) {
            Text(
                text = "Enroll Now",
                style = MaterialTheme.typography.titleSmall
            )
        }
    }
}


@PreviewLightDark
@Composable
private fun ProductBottomAppBarPreview() {
    SemestaEduAppTheme {
        ProductBottomAppBar(
            price = courses[0].price
        ) {

        }
    }
}
