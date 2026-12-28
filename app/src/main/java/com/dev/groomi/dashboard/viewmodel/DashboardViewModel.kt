package com.dev.groomi.dashboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.dashboard.repository.DashboardRepositoryInterface
import com.dev.groomi.dashboard.repository.LoadUserDashboardResult
import com.dev.groomi.dashboard.repository.UpdateThemeResult
import com.dev.groomi.shared.enums.ThemePreference
import com.dev.groomi.shared.enums.UserType
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class DashboardUiState(
    val isLoading: Boolean = false,
    val userId: UUID = UUID.randomUUID(),
    val userIsAuthenticated: Boolean = false,
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phoneNumber: String? = "",
    val photoUrl: String? = "",
    val businessGroupId: UUID? = null,
    val businessId: UUID? = null,
    val themePreference: ThemePreference = ThemePreference.SYSTEM,
    val userType: UserType? = UserType.EMPLOYEE,
    val error: String? = null,
    val emailVerified: Boolean = false
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: DashboardRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    fun loadUserDashboard() {
        viewModelScope.launch {
            when (val result = repository.loadUserDashboard()) {
                is LoadUserDashboardResult.Success -> {
                    val user = result.data.data
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            userIsAuthenticated = true,
                            userId = user.userId,
                            firstName = user.firstName,
                            lastName = user.lastName,
                            email = user.email,
                            phoneNumber = user.phoneNumber,
                            photoUrl = user.photoUrl,
                            emailVerified =  user.emailVerified,
                            businessGroupId = user.businessGroupId,
                            businessId = user.businessId,
                            themePreference =  user.themePreference,
                            userType = user.userType,
                            error = null
                        )
                    }
                }

                is LoadUserDashboardResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            userIsAuthenticated = false,
                            error = result.message
                        )
                    }
                }
            }
        }
    }

    fun updateAppTheme(){
        viewModelScope.launch {
            when(val result =  repository.updateAppTheme(uiState.value.themePreference)){
                is UpdateThemeResult.Success -> {
                    _uiState.update {
                        it.copy(
                            error = ""
                        )
                    }
                }
                is UpdateThemeResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            error = result.error
                        )
                    }
                }
            }
        }
    }

    fun onSwitchTheme(themePreference: ThemePreference) {
        _uiState.update {
            it.copy(
                themePreference = themePreference
            )
        }
    }
}

