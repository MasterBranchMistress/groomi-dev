package semestauikit.ui.navigation

import kotlinx.serialization.Serializable


@Serializable
data object HomeScreenNav

@Serializable
data class ComponentScreenNav(
    val componentId: Int,
)

@Serializable
data object CenterAlignedAppBarScreenNav

@Serializable
data object SmallAppBarScreenNav

@Serializable
data object MediumAppBarScreenNav

@Serializable
data object LargeAppBarScreenNav


@Serializable
data object BottomAppBarWithActionAndFabScreenNav

@Serializable
data object BottomAppBarWithActionScreenNav

@Serializable
data object BigImageCardScreenNav

@Serializable
data object SmallImageCardScreenNav

@Serializable
data object TextOnlyCardScreenNav

@Serializable
data object UserCommentCardScreenNav

@Serializable
data class GridScreenNav(
    val gridType: String,
    val title: String
)

@Serializable
data class ListScreenNav(
    val listType: String,
    val title: String
)

@Serializable
data object NavigationBarWithIconOnlyScreenNav

@Serializable
data object NavigationBarWithTextAndIconScreenNav

@Serializable
data object BasicNavigationDrawerScreenNav

@Serializable
data object HeaderNavigationDrawerScreenNav

@Serializable
data object BasicNavigationRailScreenNav

@Serializable
data object NavigationRailWithMenuScreenNav

@Serializable
data object NavigationRailWithMenuAndFabScreenNav

@Serializable
data object SearchScreenNav

@Serializable
data object TabWithIconOnlyScreenNav

@Serializable
data object TabWithTextAndIconScreenNav

@Serializable
data object TabWithTextOnlyScreenNav

@Serializable
data class PageScreenNav(
    val pageId: Int
)

@Serializable
data object LoginTypeOneScreenNav

@Serializable
data object LoginTypeTwoScreenNav

@Serializable
data object LoginTypeThreeScreenNav

@Serializable
data object RegisterTypeOneScreenNav

@Serializable
data object RegisterTypeTwoScreenNav

@Serializable
data object WelcomeTypeOneScreenNav


@Serializable
data object WelcomeTypeTwoScreenNav

@Serializable
data object WelcomeTypeThreeScreenNav

@Serializable
data object OtpTypeOneScreenNav

@Serializable
data object OtpTypeTwoScreenNav

@Serializable
data object ErrorStateTypeOneScreenNav

@Serializable
data object ErrorStateTypeTwoScreenNav

@Serializable
data object ProfileTypeOneScreenNav

@Serializable
data object ProfileTypeTwoScreenNav

@Serializable
data object ProfileTypeThreeScreenNav

@Serializable
data object SuccessTypeOneScreenNav

@Serializable
data object SuccessTypeTwoScreenNav

@Serializable
data object SubscriptionTypeOneScreenNav

@Serializable
data object SubscriptionTypeTwoScreenNav


@Serializable
data class TimePickerScreenNav(
    val timePickerType: String
)
