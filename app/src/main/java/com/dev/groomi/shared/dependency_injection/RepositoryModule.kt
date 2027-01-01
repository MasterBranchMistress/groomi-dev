package com.dev.groomi.shared.dependency_injection

import com.dev.groomi.appointment.repository.AppointmentRepository
import com.dev.groomi.appointment.repository.AppointmentRepositoryInterface
import com.dev.groomi.auth.repository.account_deletion.AccountDeletionRepository
import com.dev.groomi.auth.repository.account_deletion.AccountDeletionRepositoryInterface
import com.dev.groomi.auth.repository.account_verification.PendingAccountVerificationRepository
import com.dev.groomi.auth.repository.account_verification.PendingAccountVerificationRepositoryInterface
import com.dev.groomi.auth.repository.forgot_password.ForgotPasswordRepository
import com.dev.groomi.auth.repository.forgot_password.ForgotPasswordRepositoryInterface
import com.dev.groomi.auth.repository.login.LoginRepository
import com.dev.groomi.auth.repository.login.LoginRepositoryInterface
import com.dev.groomi.auth.repository.register.RegisterRepository
import com.dev.groomi.auth.repository.register.RegisterRepositoryInterface
import com.dev.groomi.auth.repository.reset_password.VerifyPasswordResetTokenRepository
import com.dev.groomi.auth.repository.reset_password.VerifyPasswordResetTokenRepositoryInterface
import com.dev.groomi.business.repository.BusinessRepository
import com.dev.groomi.business.repository.BusinessRepositoryInterface
import com.dev.groomi.dashboard.repository.DashboardRepository
import com.dev.groomi.dashboard.repository.DashboardRepositoryInterface
import com.dev.groomi.customers.repository.OwnerRepository
import com.dev.groomi.customers.repository.OwnerRepositoryInterface
import com.dev.groomi.employees.repository.EmployeeRepository
import com.dev.groomi.employees.repository.EmployeeRepositoryInterface
import com.dev.groomi.notifications.repository.NotificationRepository
import com.dev.groomi.notifications.repository.NotificationRepositoryInterface
import com.dev.groomi.pets.repository.PetRepository
import com.dev.groomi.pets.repository.PetsRepositoryInterface
import com.dev.groomi.services.repository.ServiceRepository
import com.dev.groomi.services.repository.ServiceRepositoryInterface
import com.dev.groomi.user.repository.UserRepository
import com.dev.groomi.user.repository.UserRepositoryInterface
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindLoginRepository(
        repository: LoginRepository
    ): LoginRepositoryInterface
    @Binds
    abstract fun bindRegisterRepository(
        repository: RegisterRepository
    ): RegisterRepositoryInterface

    @Binds
    abstract fun bindForgotPasswordRepository(
        repository: ForgotPasswordRepository
    ): ForgotPasswordRepositoryInterface

    @Binds
    abstract fun verifyPasswordResetRepository(
        repository: VerifyPasswordResetTokenRepository
    ): VerifyPasswordResetTokenRepositoryInterface

    @Binds
    abstract fun verifyAccountRepository(
        repository: PendingAccountVerificationRepository
    ): PendingAccountVerificationRepositoryInterface

    @Binds
    abstract fun dashboardRepository(
        repository: DashboardRepository
    ): DashboardRepositoryInterface

    @Binds
    abstract fun ownerRepository(
        repository: OwnerRepository
    ): OwnerRepositoryInterface

    @Binds
    abstract fun petRepository(
        repository: PetRepository
    ): PetsRepositoryInterface

    @Binds
    abstract fun serviceRepository(
        repository: ServiceRepository
    ): ServiceRepositoryInterface

    @Binds
    abstract fun appointmentRepository(
        repository: AppointmentRepository
    ): AppointmentRepositoryInterface

    @Binds
    abstract fun businessRepository(
        repository: BusinessRepository
    ): BusinessRepositoryInterface

    @Binds
    abstract fun userRepository(
        repository: UserRepository
    ): UserRepositoryInterface

    @Binds
    abstract fun deleteAccountRepository(
        repository: AccountDeletionRepository
    ): AccountDeletionRepositoryInterface

    @Binds
    abstract fun employeeRepository(
        repository: EmployeeRepository
    ): EmployeeRepositoryInterface

    @Binds
    abstract fun notificationRepository(
        repository: NotificationRepository
    ): NotificationRepositoryInterface


}