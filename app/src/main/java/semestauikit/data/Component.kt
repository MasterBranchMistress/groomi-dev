package semestauikit.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

import kotlinx.serialization.Serializable

@Serializable
data class Component(
    val id: Int,
    val name: String,
    val description: String,
    @DrawableRes val icon: Int,
    val total: Int
)


val components: List<Component> = listOf(
    Component(
        id = 1,
        name = "Top App Bar",
        description = "Top bar with navigation, key actions, and text",
        icon = R.drawable.toolbar_24px,
        total = 4
    ),
    Component(
        id = 2,
        name = "Bottom App Bar",
        description = "Bottom bar with navigation and key actions",
        icon = R.drawable.bottom_app_bar_24px,
        total = 2
    ),
    Component(
        id = 3,
        name = "Badges",
        description = "Show notification, counts, or status info",
        icon = R.drawable.app_badging_24px,
        total = 2
    ),
    Component(
        id = 4,
        name = "Buttons",
        description = "Let people take action with one tap",
        icon = R.drawable.buttons_alt_24px,
        total = 14
    ),
    Component(
        id = 5,
        name = "Floating Action Button",
        description = "Help people take primary action",
        icon = R.drawable.add_circle_24px,
        total = 4
    ),
    Component(
        id = 6,
        name = "Segmented Button",
        description = "Select options, switch view, or sort elements",
        icon = R.drawable.more_horiz_24px,
        total = 4
    ),
    Component(
        id = 7,
        name = "Cards",
        description = "Display content and actions about single subject",
        icon = R.drawable.stack_24px,
        total = 12
    ),
    Component(
        id = 8,
        name = "Carousel",
        description = "Collection of items that can be scrolled",
        icon = R.drawable.view_carousel_24px,
        total = 2
    ),
    Component(
        id = 9,
        name = "Checkbox",
        description = "Select one or more items from a list",
        icon = R.drawable.check_box_24px,
        total = 4
    ),
    Component(
        id = 10,
        name = "Chips",
        description = "Make selections, filter content, or trigger actions",
        icon = R.drawable.chips_24px,
        total = 4
    ),
    Component(
        id = 11,
        name = "Date Picker",
        description = "Select date or a range of dates",
        icon = R.drawable.calendar_month_24px,
        total = 3
    ),
    Component(
        id = 12,
        name = "Dialog",
        description = "Provide important prompts in a user flow",
        icon = R.drawable.dialogs_24px,
        total = 7
    ),
    Component(
        id = 13,
        name = "Grid",
        description = "List of texts and images in column & row",
        icon = R.drawable.grid_view_24px,
        total = 3
    ),
    Component(
        id = 14,
        name = "List",
        description = "Vertical indexes of text and images",
        icon = R.drawable.view_list_24px,
        total = 15
    ),
    Component(
        id = 15,
        name = "Menu",
        description = "List of choice on a temporary surface",
        icon = R.drawable.menu_24px,
        total = 2
    ),
    Component(
        id = 16,
        name = "Navigation Bar",
        description = "Switch between UI views on smaller devices",
        icon = R.drawable.bottom_navigation_24px,
        total = 2
    ),
    Component(
        id = 17,
        name = "Navigation Drawer",
        description = "Switch between UI views on larger devices",
        icon = R.drawable.side_navigation_24px,
        total = 2
    ),
    Component(
        id = 18,
        name = "Navigation Rail",
        description = "Switch between UI views on mid-sized devices",
        icon = R.drawable.more_vert_24px,
        total = 3
    ),
    Component(
        id = 19,
        name = "Progress Indicator",
        description = "Status of process in real time",
        icon = R.drawable.progress_activity_24px,
        total = 4
    ),
    Component(
        id = 20,
        name = "Radio Button",
        description = "Select one option from a set of options",
        icon = R.drawable.radio_button_checked_24px,
        total = 3
    ),
    Component(
        id = 21,
        name = "Search",
        description = "Enter a keyword or phrase to get relevant info",
        icon = R.drawable.pageview_24px,
        total = 1
    ),
    Component(
        id = 22,
        name = "Bottom Sheet",
        description = "Secondary content anchored to the bottom of the screen",
        icon = R.drawable.bottom_sheets_24px,
        total = 2
    ),
    Component(
        id = 23,
        name = "Slider",
        description = "Make selections from a range of values",
        icon = R.drawable.sliders_24px,
        total = 3
    ),
    Component(
        id = 24,
        name = "Snackbar",
        description = "Show short updates about app processes at the bottom of the screen",
        icon = R.drawable.call_to_action_24px,
        total = 3
    ),
    Component(
        id = 25,
        name = "Switch",
        description = "Toggle the selection of an item on or off",
        icon = R.drawable.toggle_on_24px,
        total = 4
    ),
    Component(
        id = 26,
        name = "Tabs",
        description = "Organize content across different screens and views",
        icon = R.drawable.tabs_24px,
        total = 3
    ),
    Component(
        id = 27,
        name = "Text Fields",
        description = "Let users enter text into a UI",
        icon = R.drawable.variables_24px,
        total = 8
    ),
    Component(
        id = 28,
        name = "Time Picker",
        description = "Help users select and set a specific time",
        icon = R.drawable.schedule_24px,
        total = 3
    ),
    Component(
        id = 29,
        name = "Tooltips",
        description = "Display brief labels or messages",
        icon = R.drawable.tooltip_24px,
        total = 2
    ),
)


val pages: List<Component> = listOf(
    Component(
        id = 1,
        name = "Login",
        description = "Let users to sign in with existing account",
        icon = R.drawable.login_24px,
        total = 3
    ),
    Component(
        id = 2,
        name = "Register",
        description = "Allow users to create new account",
        icon = R.drawable.how_to_reg_24px,
        total = 2
    ),
    Component(
        id = 3,
        name = "Onboarding",
        description = "Prompt users to register or login",
        icon = R.drawable.meeting_room_24px,
        total = 3
    ),
    Component(
        id = 4,
        name = "Two-Factor Authentication",
        description = "Security step with one time password",
        icon = R.drawable.password_24px,
        total = 2
    ),
    Component(
        id = 5,
        name = "Error State",
        description = "Occurs when there is error or no data to display",
        icon = R.drawable.hourglass_24px,
        total = 3
    ),
    Component(
        id = 6,
        name = "My Account & Profile",
        description = "User profile with personal details & settings",
        icon = R.drawable.account_box_24px,
        total = 3
    ),
    Component(
        id = 7,
        name = "Success",
        description = "Displays after a successful action",
        icon = R.drawable.check_circle_24px,
        total = 2
    ),
    Component(
        id = 8,
        name = "Subscription",
        description = "Showcase pricing tiers and benefits",
        icon = R.drawable.card_membership_24px,
        total = 2
    ),
    Component(
        id = 9,
        name = "Filter",
        description = "Help users narrow down data based on specific criteria",
        icon = R.drawable.tune_24px,
        total = 2
    ),
)
