package semestauikit.ui.components.badge.smallbadge

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgeDefaults
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R

import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun SmallBadgeView() {

    BadgedBox(
        badge = {
            Badge(
                containerColor = BadgeDefaults.containerColor,
                contentColor = contentColorFor(BadgeDefaults.containerColor)
            )
        }
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(
                R.drawable.notifications_24px),
            contentDescription = "Notification",
            modifier = Modifier.size(24.dp)
        )
    }
}


@Preview
@Composable
private fun BadgesContentPreview() {
    SemestaUIKitTheme {
        Surface {
            SmallBadgeView()
        }
    }
}