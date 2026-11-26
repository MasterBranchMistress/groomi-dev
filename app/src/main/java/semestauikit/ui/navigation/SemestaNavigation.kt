package semestauikit.ui.navigation

import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.semestalabs.semestauikit.ui.components.ComponentScreen
import com.semestalabs.semestauikit.ui.components.bottomappbar.actionandfab.BottomAppBarWithActionAndFabScreen
import com.semestalabs.semestauikit.ui.components.bottomappbar.actions.BottomAppBarWithActionScreen
import com.semestalabs.semestauikit.ui.components.card.bigimage.BigImageCardScreen
import com.semestalabs.semestauikit.ui.components.card.smallimage.SmallImageCardScreen
import com.semestalabs.semestauikit.ui.components.card.textonly.TextOnlyCardScreen
import com.semestalabs.semestauikit.ui.components.card.usercomment.UserCommentCardScreen
import com.semestalabs.semestauikit.ui.components.grid.GridScreen
import com.semestalabs.semestauikit.ui.components.list.ListScreen
import com.semestalabs.semestauikit.ui.components.navigationbar.icononly.NavigationBarWithIconOnlyScreen
import com.semestalabs.semestauikit.ui.components.navigationbar.textandicon.NavigationBarWithTextAndIconScreen
import com.semestalabs.semestauikit.ui.components.navigationdrawer.basic.BasicNavigationDrawerScreen
import com.semestalabs.semestauikit.ui.components.navigationdrawer.header.HeaderNavigationDrawerScreen
import com.semestalabs.semestauikit.ui.components.navigationrail.basic.BasicNavigationRailScreen
import com.semestalabs.semestauikit.ui.components.navigationrail.menuandfab.NavigationRailWithMenuAndFabScreen
import com.semestalabs.semestauikit.ui.components.navigationrail.withmenu.NavigationRailWithMenuScreen
import com.semestalabs.semestauikit.ui.components.search.SearchScreen
import com.semestalabs.semestauikit.ui.components.tab.icononly.TabWithIconOnlyScreen
import com.semestalabs.semestauikit.ui.components.tab.textonly.TabWithTextOnlyScreen
import com.semestalabs.semestauikit.ui.components.tab.withicon.TabWithTextAndIconScreen
import com.semestalabs.semestauikit.ui.components.timepicker.TimePickerScreen
import com.semestalabs.semestauikit.ui.components.topappbar.centeraligned.CenterAlignedAppBarScreen
import com.semestalabs.semestauikit.ui.components.topappbar.large.LargeAppBarScreen
import com.semestalabs.semestauikit.ui.components.topappbar.medium.MediumAppBarScreen
import com.semestalabs.semestauikit.ui.components.topappbar.small.SmallAppBarScreen
import com.semestalabs.semestauikit.ui.main.screen.MainScreen
import semestauikit.ui.navigation.BasicNavigationDrawerScreenNav
import semestauikit.ui.navigation.BasicNavigationRailScreenNav
import semestauikit.ui.navigation.BigImageCardScreenNav
import semestauikit.ui.navigation.BottomAppBarWithActionAndFabScreenNav
import semestauikit.ui.navigation.BottomAppBarWithActionScreenNav
import semestauikit.ui.navigation.CenterAlignedAppBarScreenNav
import semestauikit.ui.navigation.ComponentScreenNav
import semestauikit.ui.navigation.ErrorStateTypeOneScreenNav
import semestauikit.ui.navigation.ErrorStateTypeTwoScreenNav
import semestauikit.ui.navigation.GridScreenNav
import semestauikit.ui.navigation.HeaderNavigationDrawerScreenNav
import semestauikit.ui.navigation.HomeScreenNav
import semestauikit.ui.navigation.LargeAppBarScreenNav
import semestauikit.ui.navigation.ListScreenNav
import semestauikit.ui.navigation.LoginTypeOneScreenNav
import semestauikit.ui.navigation.LoginTypeThreeScreenNav
import semestauikit.ui.navigation.LoginTypeTwoScreenNav
import semestauikit.ui.navigation.MediumAppBarScreenNav
import semestauikit.ui.navigation.NavigationBarWithIconOnlyScreenNav
import semestauikit.ui.navigation.NavigationBarWithTextAndIconScreenNav
import semestauikit.ui.navigation.NavigationRailWithMenuAndFabScreenNav
import semestauikit.ui.navigation.NavigationRailWithMenuScreenNav
import semestauikit.ui.navigation.OtpTypeOneScreenNav
import semestauikit.ui.navigation.OtpTypeTwoScreenNav
import semestauikit.ui.navigation.PageScreenNav
import semestauikit.ui.navigation.ProfileTypeOneScreenNav
import semestauikit.ui.navigation.ProfileTypeThreeScreenNav
import semestauikit.ui.navigation.ProfileTypeTwoScreenNav
import semestauikit.ui.navigation.RegisterTypeOneScreenNav
import semestauikit.ui.navigation.RegisterTypeTwoScreenNav
import semestauikit.ui.navigation.SearchScreenNav
import semestauikit.ui.navigation.SmallAppBarScreenNav
import semestauikit.ui.navigation.SmallImageCardScreenNav
import semestauikit.ui.navigation.SubscriptionTypeOneScreenNav
import semestauikit.ui.navigation.SubscriptionTypeTwoScreenNav
import semestauikit.ui.navigation.SuccessTypeOneScreenNav
import semestauikit.ui.navigation.SuccessTypeTwoScreenNav
import semestauikit.ui.navigation.TabWithIconOnlyScreenNav
import semestauikit.ui.navigation.TabWithTextAndIconScreenNav
import semestauikit.ui.navigation.TabWithTextOnlyScreenNav
import semestauikit.ui.navigation.TextOnlyCardScreenNav
import semestauikit.ui.navigation.TimePickerScreenNav
import semestauikit.ui.navigation.UserCommentCardScreenNav
import semestauikit.ui.navigation.WelcomeTypeOneScreenNav
import semestauikit.ui.navigation.WelcomeTypeThreeScreenNav
import semestauikit.ui.navigation.WelcomeTypeTwoScreenNav
import com.semestalabs.semestauikit.ui.pages.PageScreen
import semestauikit.ui.pages.login.typeone.LoginTypeOneScreen
import com.semestalabs.semestauikit.ui.pages.login.typethree.LoginTypeThreeScreen
import com.semestalabs.semestauikit.ui.pages.login.typetwo.LoginTypeTwoScreen
import com.semestalabs.semestauikit.ui.pages.onboarding.typeone.WelcomeTypeOneScreen
import com.semestalabs.semestauikit.ui.pages.onboarding.typethree.WelcomeTypeThreeScreen
import com.semestalabs.semestauikit.ui.pages.onboarding.typetwo.WelcomeTypeTwoScreen
import com.semestalabs.semestauikit.ui.pages.otp.typeone.OtpTypeOneScreen
import com.semestalabs.semestauikit.ui.pages.otp.typetwo.OtpTypeTwoScreen
import com.semestalabs.semestauikit.ui.pages.profile.typeone.ProfileTypeOneScreen
import com.semestalabs.semestauikit.ui.pages.profile.typethree.ProfileTypeThreeScreen
import com.semestalabs.semestauikit.ui.pages.profile.typetwo.ProfileTypeTwoScreen
import com.semestalabs.semestauikit.ui.pages.register.typeone.RegisterTypeOneScreen
import com.semestalabs.semestauikit.ui.pages.register.typetwo.RegisterTypeTwoScreen
import com.semestalabs.semestauikit.ui.pages.state.typeone.ErrorStateTypeOneScreen
import com.semestalabs.semestauikit.ui.pages.state.typetwo.ErrorStateTypeTwoScreen
import com.semestalabs.semestauikit.ui.pages.subscription.typeone.SubscriptionTypeOneScreen
import com.semestalabs.semestauikit.ui.pages.subscription.typetwo.SubscriptionTypeTwoScreen
import com.semestalabs.semestauikit.ui.pages.success.typeone.SuccessTypeOneScreen
import com.semestalabs.semestauikit.ui.pages.success.typetwo.SuccessTypeTwoScreen
import com.semestalabs.semestauikit.utils.fadeInTransition
import com.semestalabs.semestauikit.utils.slideInTransition

@Composable
fun Navigation(navHostController: NavHostController) {
    NavHost(
        navController = navHostController,
        startDestination = HomeScreenNav,
        enterTransition = { fadeInTransition() + slideInTransition() },
        exitTransition = { ExitTransition.None }
    ) {

        // Components Page
        composable<HomeScreenNav> {
            MainScreen(
                context = LocalContext.current,
                navHostController = navHostController
            )
        }

        composable<ComponentScreenNav> {
            val args = it.toRoute<ComponentScreenNav>()
            ComponentScreen(
                navHostController = navHostController,
                componentId = args.componentId
            )
        }

        composable<CenterAlignedAppBarScreenNav> {
            CenterAlignedAppBarScreen()
        }

        composable<SmallAppBarScreenNav> {
            SmallAppBarScreen()
        }

        composable<MediumAppBarScreenNav> {
            MediumAppBarScreen()
        }

        composable<LargeAppBarScreenNav> {
            LargeAppBarScreen()
        }

        composable<BottomAppBarWithActionAndFabScreenNav> {
            BottomAppBarWithActionAndFabScreen()
        }

        composable<BottomAppBarWithActionScreenNav> {
            BottomAppBarWithActionScreen()
        }

        composable<BigImageCardScreenNav> {
            BigImageCardScreen()
        }

        composable<SmallImageCardScreenNav> {
            SmallImageCardScreen()
        }

        composable<TextOnlyCardScreenNav> {
            TextOnlyCardScreen()
        }

        composable<UserCommentCardScreenNav> {
            UserCommentCardScreen()
        }

        composable<GridScreenNav> {
            val args = it.toRoute<GridScreenNav>()
            GridScreen(
                gridType = args.gridType,
                title = args.title,
                navHostController = navHostController
            )
        }

        composable<ListScreenNav> {
            val args = it.toRoute<ListScreenNav>()
            ListScreen(
                listType = args.listType,
                title = args.title,
                navHostController = navHostController
            )
        }

        composable<NavigationBarWithIconOnlyScreenNav> {
            NavigationBarWithIconOnlyScreen()
        }

        composable<NavigationBarWithTextAndIconScreenNav> {
            NavigationBarWithTextAndIconScreen()
        }

        composable<BasicNavigationDrawerScreenNav> {
            BasicNavigationDrawerScreen()
        }

        composable<HeaderNavigationDrawerScreenNav> {
            HeaderNavigationDrawerScreen()
        }


        composable<BasicNavigationRailScreenNav> {
            BasicNavigationRailScreen()
        }


        composable<NavigationRailWithMenuScreenNav> {
            NavigationRailWithMenuScreen()
        }


        composable<NavigationRailWithMenuAndFabScreenNav> {
            NavigationRailWithMenuAndFabScreen()
        }

        composable<SearchScreenNav> {
            SearchScreen()
        }

        composable<TabWithIconOnlyScreenNav> {
            TabWithIconOnlyScreen()
        }

        composable<TabWithTextAndIconScreenNav> {
            TabWithTextAndIconScreen()
        }

        composable<TabWithTextOnlyScreenNav> {
            TabWithTextOnlyScreen()
        }

        composable<TimePickerScreenNav> {
            val args = it.toRoute<TimePickerScreenNav>()
            TimePickerScreen(
                timePickerType = args.timePickerType,
                navHostController = navHostController
            )
        }

        composable<PageScreenNav> {
            val args = it.toRoute<PageScreenNav>()
            PageScreen(
                navHostController = navHostController,
                pageId = args.pageId
            )
        }

        composable<LoginTypeOneScreenNav> {
            LoginTypeOneScreen()
        }

        composable<LoginTypeTwoScreenNav> {
            LoginTypeTwoScreen()
        }

        composable<LoginTypeThreeScreenNav> {
            LoginTypeThreeScreen()
        }

        composable<RegisterTypeOneScreenNav> {
            RegisterTypeOneScreen()
        }

        composable<RegisterTypeTwoScreenNav> {
            RegisterTypeTwoScreen()
        }

        composable<WelcomeTypeOneScreenNav> {
            WelcomeTypeOneScreen()
        }

        composable<WelcomeTypeTwoScreenNav> {
            WelcomeTypeTwoScreen()
        }

        composable<WelcomeTypeThreeScreenNav> {
            WelcomeTypeThreeScreen()
        }

        composable<OtpTypeOneScreenNav> {
            OtpTypeOneScreen()
        }

        composable<OtpTypeTwoScreenNav> {
            OtpTypeTwoScreen()
        }

        composable<ErrorStateTypeOneScreenNav> {
            ErrorStateTypeOneScreen()
        }

        composable<ErrorStateTypeTwoScreenNav> {
            ErrorStateTypeTwoScreen()
        }

        composable<ProfileTypeOneScreenNav> {
            ProfileTypeOneScreen()
        }

        composable<ProfileTypeTwoScreenNav> {
            ProfileTypeTwoScreen()
        }

        composable<ProfileTypeThreeScreenNav> {
            ProfileTypeThreeScreen()
        }

        composable<SuccessTypeOneScreenNav> {
            SuccessTypeOneScreen()
        }

        composable<SuccessTypeTwoScreenNav> {
            SuccessTypeTwoScreen()
        }

        composable<SubscriptionTypeOneScreenNav> {
            SubscriptionTypeOneScreen()
        }

        composable<SubscriptionTypeTwoScreenNav> {
            SubscriptionTypeTwoScreen()
        }


    }
}
