package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun AccountHeader(
    modifier: Modifier = Modifier,
    name: String,
    email: String,
    @DrawableRes profilePicture: Int,
    onEditClicked: () -> Unit = {}
) {
    OutlinedCard(
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Image(
                painter = painterResource(profilePicture),
                contentDescription = "Profile Picture",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8.dp))

            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleLarge,
                )
                Text(
                    text = email,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Light,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "Gold Member",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFA87F03),
                    modifier = Modifier
                        .background(
                            color = Color(0xFFF5CE92),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
            IconButton(
                onClick = {
                    onEditClicked()
                },
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.edit_24px),
                    contentDescription = "Edit",
                    tint = MaterialTheme.colorScheme.outline,
                )
            }
        }
    }
}



@PreviewLightDark
@Composable
private fun AccountContentPreview() {
    SemestaShoppingAppTheme {
        Surface {
            AccountHeader(
                name = "Laura Bennett",
                email = "laura.bennet@website.com",
                profilePicture = R.drawable.sample_user_profile_08
            ) {

            }
        }
    }
}
