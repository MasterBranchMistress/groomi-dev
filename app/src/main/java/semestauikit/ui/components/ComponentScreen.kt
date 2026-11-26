package com.semestalabs.semestauikit.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.navigation.NavHostController
import com.dev.groomi.R
import semestauikit.data.components
import semestauikit.ui.components.badge.BadgesContent
import com.semestalabs.semestauikit.ui.components.bottomappbar.BottomAppBarContent
import com.semestalabs.semestauikit.ui.components.bottomsheet.BottomSheetContent
import com.semestalabs.semestauikit.ui.components.button.ButtonsContent
import com.semestalabs.semestauikit.ui.components.card.CardsContent
import com.semestalabs.semestauikit.ui.components.carousel.CarouselContent
import com.semestalabs.semestauikit.ui.components.checkbox.CheckboxContent
import com.semestalabs.semestauikit.ui.components.chip.ChipsContent
import com.semestalabs.semestauikit.ui.components.datepicker.DatePickerContent
import com.semestalabs.semestauikit.ui.components.dialog.DialogContent
import com.semestalabs.semestauikit.ui.components.fab.FabsContent
import com.semestalabs.semestauikit.ui.components.grid.GridContent
import com.semestalabs.semestauikit.ui.components.list.ListContent
import com.semestalabs.semestauikit.ui.components.menu.MenuContent
import com.semestalabs.semestauikit.ui.components.navigationbar.NavigationBarContent
import com.semestalabs.semestauikit.ui.components.navigationdrawer.NavigationDrawerContent
import com.semestalabs.semestauikit.ui.components.navigationrail.NavigationRailContent
import com.semestalabs.semestauikit.ui.components.progress.ProgressIndicatorContent
import com.semestalabs.semestauikit.ui.components.radiobutton.RadioButtonContent
import com.semestalabs.semestauikit.ui.components.search.SearchContent
import com.semestalabs.semestauikit.ui.components.segmentedbutton.SegmentedButtonContent
import com.semestalabs.semestauikit.ui.components.slider.SliderContent
import com.semestalabs.semestauikit.ui.components.snackbar.SnackbarContent
import com.semestalabs.semestauikit.ui.components.switch.SwitchContent
import com.semestalabs.semestauikit.ui.components.tab.TabContent
import com.semestalabs.semestauikit.ui.components.textfield.TextFieldContent
import com.semestalabs.semestauikit.ui.components.timepicker.TimePickerContent
import com.semestalabs.semestauikit.ui.components.tooltip.TooltipContent
import com.semestalabs.semestauikit.ui.components.topappbar.TopAppBarContent
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentScreen(
    navHostController: NavHostController,
    componentId: Int
) {

    val component = components.find { component ->
        component.id == componentId
    } ?: components[0]

    SemestaUIKitTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = component.name ?: "",
                            style = MaterialTheme.typography.titleLarge
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            navHostController.popBackStack()
                        }) {
                            Icon(
                                imageVector = ImageVector.vectorResource(
                                    R.drawable.arrow_back_24px),
                                contentDescription = "Back"
                            )
                        }
                    },
                    colors = TopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        scrolledContainerColor = MaterialTheme.colorScheme.primary,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        actionIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    )
                )
            },
            containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding ->

            Box(
                modifier = Modifier.padding(innerPadding)
            ) {
                when (component.id) {
                    components[0].id -> TopAppBarContent(navHostController)
                    components[1].id -> BottomAppBarContent(navHostController)
                    components[2].id -> BadgesContent()
                    components[3].id -> ButtonsContent()
                    components[4].id -> FabsContent()
                    components[5].id -> SegmentedButtonContent()
                    components[6].id -> CardsContent(navHostController)
                    components[7].id -> CarouselContent()
                    components[8].id -> CheckboxContent()
                    components[9].id -> ChipsContent()
                    components[10].id -> DatePickerContent()
                    components[11].id -> DialogContent()
                    components[12].id -> GridContent(navHostController)
                    components[13].id -> ListContent(navHostController)
                    components[14].id -> MenuContent()
                    components[15].id -> NavigationBarContent(navHostController)
                    components[16].id -> NavigationDrawerContent(navHostController)
                    components[17].id -> NavigationRailContent(navHostController)
                    components[18].id -> ProgressIndicatorContent()
                    components[19].id -> RadioButtonContent()
                    components[20].id -> SearchContent(navHostController)
                    components[21].id -> BottomSheetContent()
                    components[22].id -> SliderContent()
                    components[23].id -> SnackbarContent()
                    components[24].id -> SwitchContent()
                    components[25].id -> TabContent(navHostController)
                    components[26].id -> TextFieldContent()
                    components[27].id -> TimePickerContent(navHostController)
                    components[28].id -> TooltipContent()
                }
            }
        }
    }
}

