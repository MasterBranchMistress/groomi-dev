package com.dev.groomi.shared.dependency_injection

import android.content.Context
import com.dev.groomi.appointment.api.AppointmentApi
import com.dev.groomi.auth.api.AuthenticationApi
import com.dev.groomi.business.api.BusinessApi
import com.dev.groomi.dashboard.api.DashboardApi
import com.dev.groomi.customers.api.OwnerApi
import com.dev.groomi.employees.api.EmployeeApi
import com.dev.groomi.notifications.api.NotificationApi
import com.dev.groomi.pets.api.PetApi
import com.dev.groomi.services.api.ServiceApi
import com.dev.groomi.shared.aws.api.AwsApi
import com.dev.groomi.shared.local.auth.AuthInterceptor
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.network.NetworkConstants
import com.dev.groomi.user.api.UserApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideTokenManager(
        @ApplicationContext context: Context
    ): TokenManager =
        TokenManager(context)

    @Provides
    @Singleton
    fun provideAuthInterceptor(
        tokenManager: TokenManager
    ): AuthInterceptor = AuthInterceptor(tokenManager
    )
    @Provides
    @Singleton
    fun provideOkHttpClient(
        authInterceptor: AuthInterceptor
    ): OkHttpClient {

        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(NetworkConstants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideAuthenticationApi(
        retrofit: Retrofit
    ): AuthenticationApi =
        retrofit.create(AuthenticationApi::class.java)

    @Provides
    @Singleton
    fun provideDashboardApi(
        retrofit: Retrofit
    ): DashboardApi =
        retrofit.create(DashboardApi::class.java)

    @Provides
    @Singleton
    fun provideOwnerApi(
        retrofit: Retrofit
    ): OwnerApi =
        retrofit.create(OwnerApi::class.java)

    @Provides
    @Singleton
    fun providePetApi(
        retrofit: Retrofit
    ): PetApi = retrofit.create(PetApi::class.java)

    @Provides
    @Singleton
    fun provideAwsApi(
        retrofit: Retrofit
    ): AwsApi = retrofit.create(AwsApi::class.java)

    @Provides
    @Singleton
    fun provideServicesApi(
        retrofit: Retrofit
    ): ServiceApi = retrofit.create(ServiceApi::class.java)

    @Provides
    @Singleton
    fun provideAppointmentApi(
        retrofit: Retrofit
    ): AppointmentApi = retrofit.create(AppointmentApi::class.java)

    @Provides
    @Singleton
    fun provideBusinessApi(
        retrofit: Retrofit
    ): BusinessApi = retrofit.create(BusinessApi::class.java)


    @Provides
    @Singleton
    fun provideUserApi(
        retrofit: Retrofit
    ): UserApi = retrofit.create(UserApi::class.java)

    @Provides
    @Singleton
    fun employeeApi(
        retrofit: Retrofit
    ): EmployeeApi = retrofit.create(EmployeeApi::class.java)

    @Provides
    @Singleton
    fun notificationApi(
        retrofit: Retrofit
    ): NotificationApi = retrofit.create(NotificationApi::class.java)



}