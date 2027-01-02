package com.dev.groomi.notifications.viewmodel

import com.dev.groomi.notifications.dto.ReadNotificationResponse
import com.dev.groomi.notifications.dto.ReadNotificationsRequest
import com.dev.groomi.notifications.repository.NotificationRepositoryInterface
import com.dev.groomi.notifications.repository.ReadNotificationsResult
import com.dev.groomi.shared.local.auth.TokenManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.notifications.dto.MarkAsReadRequest
import com.dev.groomi.notifications.repository.MarkAsReadResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ReadNotificationsUiState(
    val isLoading: Boolean = false,
    val notifications: List<ReadNotificationResponse> = emptyList(),
    val notificationsDialogIsOpen: Boolean =  false,
    val error: String? = ""
)

@HiltViewModel
class ReadNotificationsViewModel @Inject constructor(
    private val repository: NotificationRepositoryInterface,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReadNotificationsUiState())
    val uiState: StateFlow<ReadNotificationsUiState> = _uiState.asStateFlow()

    private fun onLoadNotifications() {
        setLoadingState(true)
        viewModelScope.launch {
            when (val result = repository.readNotifications(
                ReadNotificationsRequest(tokenManager.getToken().toString())
            )) {
                is ReadNotificationsResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            notifications = result.data.data.notifications
                        )
                    }
                }

                is ReadNotificationsResult.Failure -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = result.error
                        )
                    }
                }
            }
        }
    }

    fun onMarkAsRead(notificationId: UUID){
        viewModelScope.launch {
            val request = MarkAsReadRequest(notificationId)
            when(val result =  repository.markAsRead(request)){
                is MarkAsReadResult.Success -> {
                    onLoadNotifications()
                    _uiState.update {
                        it.copy(
                            error = ""
                        )
                    }
                }
                is MarkAsReadResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            error =  result.error
                        )
                    }
                }
            }
        }
    }
    fun onOpenNotificationsDialog(){
        onLoadNotifications()
        _uiState.update {
            it.copy(
                notificationsDialogIsOpen = true
            )
        }
    }

    fun onCloseNotificationsDialog(){
        _uiState.update {
            it.copy(
                notificationsDialogIsOpen = false
            )
        }
    }


    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

