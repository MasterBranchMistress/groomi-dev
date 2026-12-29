package com.dev.groomi.shared.navigation

sealed class Screen(val route: String) {

    object Login : Screen("login")

    object Register : Screen("register")

    object RegisterSuccess: Screen("register-success")

    object AccountVerificationSuccess: Screen("account-verify-success")

    object ForgotPassword : Screen("forgot-password")

    object ResetPassword : Screen("reset-password?token={token}")

    object PendingResetLink: Screen("pending-reset-link")

    object Dashboard : Screen("dashboard")

    object Clients : Screen("clients")

    object ClientDetails : Screen("client/{clientId}")

    object Pets : Screen("pets")

    object PetDetails : Screen("pet/{petId}")
    object DeletePetSuccess: Screen("delete-pet-success")

    object Appointments : Screen("appointments")

    object AppointmentDetails : Screen("appointments/{appointmentId}")

    object Expenses : Screen("expenses")

    object Team : Screen("team")

    object Settings : Screen("settings")

    object  Customers: Screen("customers")

    object Customer : Screen("customer/{customerId}")
    object AddCustomer: Screen("create-customer")

    object AddCustomerSuccess: Screen("create-customer-success")
    object DeleteCustomerSuccess: Screen("delete-customer-success")
    object UpdateCustomerSuccess: Screen("update-customer-success")
    object Pet : Screen("pets/{petId}")
    object AddPet: Screen("add-pet/{customerId}")
    object AddPetSuccess: Screen("add-pet-success")
    object UpdatePetSuccess: Screen("update-pet-success")
    object Services: Screen("services")
    object Business: Screen("business/{businessId}")
    object Employee: Screen("user/{userId}")
}