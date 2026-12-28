package com.dev.groomi.business.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.business.dto.delete.DeleteBusinessRequest
import com.dev.groomi.business.repository.BusinessRepositoryInterface
import com.dev.groomi.business.repository.DeleteBusinessResult
import com.dev.groomi.business.repository.ReadBusinessResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class DeleteBusinessUiState(
    val isLoading: Boolean = false,
    val deleteBusinessDialogIsOpen: Boolean =  false,
    val businessLogo: String? = "",
    val name: String? = "",
    val error: String? = ""
)

@HiltViewModel
class DeleteBusinessViewModel @Inject constructor(
    private val repository: BusinessRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(DeleteBusinessUiState())
    val uiState: StateFlow<DeleteBusinessUiState> = _uiState.asStateFlow()

    fun onDeleteBusiness(businessId: UUID) {
    setLoadingState(true)
        viewModelScope.launch {
            when(val result =  repository.deleteBusiness(businessId)){
                is DeleteBusinessResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = ""
                        )
                    }
                }
                is DeleteBusinessResult.Failure -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error =  result.error
                        )
                    }
                }
            }
        }
    }
    fun initialize(businessId: UUID){
        viewModelScope.launch {
            when(val result =  repository.readBusiness(businessId = businessId)){
                is ReadBusinessResult.Success -> {
                    _uiState.update {
                        it.copy(
                            businessLogo = result.data.data.businessLogo,
                            name = result.data.data.name
                        )
                    }
                }
                is ReadBusinessResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            error = result.error
                        )
                    }
                }
            }
        }
    }
    fun onOpenDeleteBusinessDialog() {
    _uiState.update {
        it.copy(
            deleteBusinessDialogIsOpen = true
        )
        }
    }
    fun onCloseDeleteBusinessDialog() {
        _uiState.update {
            it.copy(
                deleteBusinessDialogIsOpen = false
            )
        }
    }



    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

