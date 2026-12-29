package com.dev.groomi.shared.navigation


import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.dev.groomi.appointment.navigation.AppointmentsRoute
import com.dev.groomi.auth.navigation.auth.ForgotPasswordRoute
import com.dev.groomi.auth.navigation.auth.LoginRoute
import com.dev.groomi.auth.navigation.auth.PendingResetLinkRoute
import com.dev.groomi.auth.navigation.auth.RegisterRoute
import com.dev.groomi.auth.navigation.auth.RegisterSuccessRoute
import com.dev.groomi.auth.navigation.auth.ResetPasswordRoute
import com.dev.groomi.auth.navigation.auth.SuccessfulAccountVerificationRoute
import com.dev.groomi.business.navigation.BusinessSummaryRoute
import com.dev.groomi.customers.navigation.AddCustomerRoute
import com.dev.groomi.customers.navigation.AddCustomerSuccessRoute
import com.dev.groomi.customers.navigation.CustomerListRoute
import com.dev.groomi.customers.navigation.DeleteCustomerSuccessRoute
import com.dev.groomi.customers.navigation.OwnerSummaryRoute
import com.dev.groomi.customers.navigation.UpdateCustomerSuccessRoute
import com.dev.groomi.customers.ui.AddCustomerScreen
import com.dev.groomi.customers.ui.DeleteCustomerSuccessScreen
import com.dev.groomi.customers.ui.UpdateCustomerSuccessScreen
import com.dev.groomi.dashboard.navigation.DashboardRoute
import com.dev.groomi.employees.navigation.EmployeeSummaryRoute
import com.dev.groomi.pets.navigation.AddPetRoute
import com.dev.groomi.pets.navigation.AddPetSuccessRoute
import com.dev.groomi.pets.navigation.DeletePetSuccessRoute
import com.dev.groomi.pets.navigation.PetSummaryRoute
import com.dev.groomi.pets.navigation.UpdatePetSuccessRoute
import com.dev.groomi.services.navigation.ServicesRoute
import java.util.UUID


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Login.route) {
        composable(
            route = Screen.Customer.route,
            arguments = listOf(
                navArgument("customerId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val customerId = UUID.fromString(
                backStackEntry.arguments?.getString("customerId")
            )

            OwnerSummaryRoute(
                navController = navController,
                customerId = customerId
            )
        }
        navigation(
            startDestination = Screen.AddCustomer.route,
            route = "add-customer"
        ) {
            composable(Screen.DeleteCustomerSuccess.route) {
                DeleteCustomerSuccessRoute(navController)
            }
            composable(Screen.AddCustomer.route) {
                AddCustomerRoute(navController)
            }

            composable(Screen.AddCustomerSuccess.route) {
                AddCustomerSuccessRoute(navController)
            }
            composable(Screen.UpdateCustomerSuccess.route) {
                UpdateCustomerSuccessRoute(navController)
            }
        }
        composable(Screen.DeletePetSuccess.route) {
            DeletePetSuccessRoute(navController)
        }
        composable(
            route = Screen.AddPet.route,
            arguments = listOf(
                navArgument("customerId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val customerId = UUID.fromString(
                backStackEntry.arguments?.getString("customerId")
            )
            AddPetRoute(
                navController = navController,
                customerId = customerId
            )
        }
        composable(Screen.AddPetSuccess.route) {
            AddPetSuccessRoute(navController)
        }
        composable(Screen.UpdatePetSuccess.route) {
            UpdatePetSuccessRoute(navController)
        }
        composable(Screen.Customers.route) {
            CustomerListRoute(navController)
        }
        composable(Screen.Login.route) {
            LoginRoute(navController)
        }
        composable(Screen.Register.route) {
            RegisterRoute(navController)
        }
        composable(Screen.Dashboard.route) {
            DashboardRoute(navController)
        }
        composable(Screen.Appointments.route){
            AppointmentsRoute(navController)
        }
        composable(
            route = "services/{businessId}",
            arguments = listOf(
                navArgument("businessId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val businessId = UUID.fromString(
                backStackEntry.arguments?.getString("businessId")
            )

            ServicesRoute(
                navController = navController,
                businessId = businessId
            )
        }
        composable(
            route = Screen.Business.route,
            arguments = listOf(
                navArgument("businessId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val businessId = UUID.fromString(
                backStackEntry.arguments?.getString("businessId")
            )

            BusinessSummaryRoute(
                navController = navController,
                businessId =  businessId
            )
        }



        composable(Screen.ForgotPassword.route) {
            ForgotPasswordRoute(navController)
        }
        composable(Screen.PendingResetLink.route) {
            PendingResetLinkRoute(navController)
        }
        composable(Screen.RegisterSuccess.route) {
            RegisterSuccessRoute(navController)
        }
        composable(
            Screen.AccountVerificationSuccess.route,
            deepLinks = listOf(
                navDeepLink {
                    uriPattern = "groomr://verify-new-account?token={token}"
                }
            )) {
            SuccessfulAccountVerificationRoute(navController)
        }
        composable(
            Screen.ResetPassword.route,
            deepLinks = listOf(
                navDeepLink {
                    uriPattern = "groomr://reset-password?token={token}"
                }
            )
        ) { backStackEntry ->

            val token = backStackEntry.arguments?.getString("token")

            ResetPasswordRoute(
                navController = navController,
                token = token
            )
        }
        composable(
            route = Screen.Pet.route,
            arguments = listOf(
                navArgument("petId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val petId = UUID.fromString(
                backStackEntry.arguments?.getString("petId")
            )
            PetSummaryRoute(
                navController = navController,
                petId = petId
            )
        }

        composable(Screen.DeletePetSuccess.route) {
            DeletePetSuccessRoute(navController)
        }
        composable(
            route = Screen.AddPet.route,
            arguments = listOf(
                navArgument("customerId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val customerId = UUID.fromString(
                backStackEntry.arguments?.getString("customerId")
            )
            AddPetRoute(
                navController = navController,
                customerId = customerId
            )
        }

        composable(
            route = Screen.Employee.route,
            arguments = listOf(
                navArgument("userId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val userId = UUID.fromString(
                backStackEntry.arguments?.getString("userId")
            )
            EmployeeSummaryRoute(
                navController = navController,
                userId = userId
            )
        }
    }
}

