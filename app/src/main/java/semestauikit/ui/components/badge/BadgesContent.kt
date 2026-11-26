package semestauikit.ui.components.badge

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.badge.largebadge.LargeBadgeView
import semestauikit.ui.components.badge.smallbadge.SmallBadgeView

@Composable
fun BadgesContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(24.dp)) {

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 128.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {

                // Small Badge
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.heightIn(min = 128.dp)
                ) {

                    TitleView("Small Badge")
                    SmallBadgeView()
                }
            }
            item {

                // Large Badge
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.heightIn(min = 128.dp)
                ) {

                    TitleView("Large Badge")
                    LargeBadgeView()
                }
            }
        }

    }
}