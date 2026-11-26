package com.semestalabs.semestauikit.ui.components.list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.semestalabs.semestauikit.ui.components.list.oneline.OneLineTextOnlyItem
import com.semestalabs.semestauikit.ui.components.list.oneline.OneLineWithAvatarImageItem
import com.semestalabs.semestauikit.ui.components.list.oneline.OneLineWithIconItem
import com.semestalabs.semestauikit.ui.components.list.oneline.OneLineWithImageItem
import com.semestalabs.semestauikit.ui.components.list.oneline.OneLineWithTextAvatarItem
import com.semestalabs.semestauikit.ui.components.list.threeline.ThreeLineTextOnlyItem
import com.semestalabs.semestauikit.ui.components.list.threeline.ThreeLineWithAvatarImageItem
import com.semestalabs.semestauikit.ui.components.list.threeline.ThreeLineWithIconItem
import com.semestalabs.semestauikit.ui.components.list.threeline.ThreeLineWithImageItem
import com.semestalabs.semestauikit.ui.components.list.threeline.ThreeLineWithTextAvatarItem
import com.semestalabs.semestauikit.ui.components.list.twoline.TwoLineTextOnlyItem
import com.semestalabs.semestauikit.ui.components.list.twoline.TwoLineWithAvatarImageItem
import com.semestalabs.semestauikit.ui.components.list.twoline.TwoLineWithIconItem
import com.semestalabs.semestauikit.ui.components.list.twoline.TwoLineWithImageItem
import com.semestalabs.semestauikit.ui.components.list.twoline.TwoLineWithTextAvatarItem
import com.semestalabs.semestauikit.ui.components.topappbar.small.SmallAppBarView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


enum class ListType {
    OneLineTextOnly, OneLineWithIcon, OneLineWithTextAvatar, OneLineWithAvatarImage, OneLineWithImage,
    TwoLineTextOnly, TwoLineWithIcon, TwoLineWithTextAvatar, TwoLineWithAvatarImage, TwoLineWithImage,
    ThreeLineTextOnly, ThreeLineWithIcon, ThreeLineWithTextAvatar, ThreeLineWithAvatarImage, ThreeLineWithImage,
}

@Composable
fun ListScreen(
    listType: String,
    title: String,
    navHostController: NavHostController
) {

    SemestaUIKitTheme {
        Scaffold(
            topBar = { SmallAppBarView(title) },
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .fillMaxHeight()
            ) {
                when(listType) {
                    ListType.OneLineTextOnly.name -> OneLineTextOnlyItem()
                    ListType.OneLineWithIcon.name -> OneLineWithIconItem()
                    ListType.OneLineWithTextAvatar.name -> OneLineWithTextAvatarItem()
                    ListType.OneLineWithAvatarImage.name -> OneLineWithAvatarImageItem()
                    ListType.OneLineWithImage.name -> OneLineWithImageItem()
                    ListType.TwoLineTextOnly.name -> TwoLineTextOnlyItem()
                    ListType.TwoLineWithIcon.name -> TwoLineWithIconItem()
                    ListType.TwoLineWithTextAvatar.name -> TwoLineWithTextAvatarItem()
                    ListType.TwoLineWithAvatarImage.name -> TwoLineWithAvatarImageItem()
                    ListType.TwoLineWithImage.name -> TwoLineWithImageItem()
                    ListType.ThreeLineTextOnly.name -> ThreeLineTextOnlyItem()
                    ListType.ThreeLineWithIcon.name -> ThreeLineWithIconItem()
                    ListType.ThreeLineWithTextAvatar.name -> ThreeLineWithTextAvatarItem()
                    ListType.ThreeLineWithAvatarImage.name -> ThreeLineWithAvatarImageItem()
                    ListType.ThreeLineWithImage.name -> ThreeLineWithImageItem()
                }


            }
        }
    }
}