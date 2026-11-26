package com.semestalabs.semestauikit.ui.components.dialog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.dialog.basic.BasicDialogView
import com.semestalabs.semestauikit.ui.components.dialog.fullscreen.FullScreenDialogView
import com.semestalabs.semestauikit.ui.components.dialog.multipleselection.DialogWithMultipleSelectionView
import com.semestalabs.semestauikit.ui.components.dialog.singleselection.DialogWithSingleSelectionView
import com.semestalabs.semestauikit.ui.components.dialog.withicon.DialogWithIconView
import com.semestalabs.semestauikit.ui.components.dialog.withimage.DialogWithImageView
import com.semestalabs.semestauikit.ui.components.dialog.withlist.DialogWithListView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun DialogContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            BasicDialogView()
            DialogWithIconView()
            DialogWithListView()
            DialogWithImageView()
            DialogWithSingleSelectionView()
            DialogWithMultipleSelectionView()
            FullScreenDialogView()
        }


    }
}


@Preview
@Composable
private fun DialogContentPreview() {
    SemestaUIKitTheme {
        Surface {
            DialogContent()
        }
    }
}