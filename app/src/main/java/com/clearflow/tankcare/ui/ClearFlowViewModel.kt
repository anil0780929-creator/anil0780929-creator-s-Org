package com.clearflow.tankcare.ui

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.clearflow.tankcare.data.local.LeadEntity
import com.clearflow.tankcare.data.repository.LeadFormInput
import com.clearflow.tankcare.data.repository.LeadRepository
import com.clearflow.tankcare.data.repository.LeadSubmissionResult
import com.clearflow.tankcare.data.repository.LeadValidationErrors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@Immutable
data class ClearFlowUiState(
    val formInput: LeadFormInput = LeadFormInput(),
    val errors: LeadValidationErrors = LeadValidationErrors(),
    val isSubmitting: Boolean = false,
    val expandedFaqIndex: Int? = null,
    val menuExpanded: Boolean = false,
    val savedLeads: List<LeadEntity> = emptyList(),
    val snackbarMessage: String? = null
)

class ClearFlowViewModel(
    private val repository: LeadRepository
) : ViewModel() {

    private val _formState = MutableStateFlow(ClearFlowUiState())

    val uiState: StateFlow<ClearFlowUiState> = combine(
        _formState,
        repository.recentLeads
    ) { state, leads ->
        state.copy(savedLeads = leads)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ClearFlowUiState()
    )

    fun toggleMenu() {
        _formState.update { it.copy(menuExpanded = !it.menuExpanded) }
    }

    fun closeMenu() {
        _formState.update { it.copy(menuExpanded = false) }
    }

    fun toggleFaq(index: Int) {
        _formState.update {
            it.copy(expandedFaqIndex = if (it.expandedFaqIndex == index) null else index)
        }
    }

    fun updateName(value: String) {
        _formState.update {
            it.copy(
                formInput = it.formInput.copy(name = value),
                errors = it.errors.copy(name = null)
            )
        }
    }

    fun updatePhone(value: String) {
        _formState.update {
            it.copy(
                formInput = it.formInput.copy(phone = value),
                errors = it.errors.copy(phone = null)
            )
        }
    }

    fun updateEmail(value: String) {
        _formState.update {
            it.copy(
                formInput = it.formInput.copy(email = value),
                errors = it.errors.copy(email = null)
            )
        }
    }

    fun updateLocation(value: String) {
        _formState.update {
            it.copy(
                formInput = it.formInput.copy(location = value),
                errors = it.errors.copy(location = null)
            )
        }
    }

    fun updateServiceType(value: String) {
        _formState.update {
            it.copy(
                formInput = it.formInput.copy(serviceType = value),
                errors = it.errors.copy(serviceType = null)
            )
        }
    }

    fun updatePropertyType(value: String) {
        _formState.update {
            it.copy(formInput = it.formInput.copy(propertyType = value))
        }
    }

    fun updateMessage(value: String) {
        _formState.update {
            it.copy(formInput = it.formInput.copy(message = value))
        }
    }

    fun preselectService(serviceType: String) {
        _formState.update {
            it.copy(
                formInput = it.formInput.copy(serviceType = serviceType),
                errors = it.errors.copy(serviceType = null)
            )
        }
    }

    fun submitQuoteRequest() {
        val current = _formState.value
        if (current.isSubmitting) return

        val validationErrors = repository.validate(current.formInput)
        if (validationErrors.hasErrors) {
            _formState.update { it.copy(errors = validationErrors) }
            return
        }

        viewModelScope.launch {
            _formState.update { it.copy(isSubmitting = true) }
            when (val result = repository.submitLead(current.formInput)) {
                is LeadSubmissionResult.Success -> {
                    _formState.update {
                        it.copy(
                            isSubmitting = false,
                            formInput = LeadFormInput(),
                            errors = LeadValidationErrors(),
                            snackbarMessage = "Request submitted! We'll contact you soon."
                        )
                    }
                }
                is LeadSubmissionResult.ValidationError -> {
                    _formState.update {
                        it.copy(isSubmitting = false, errors = result.errors)
                    }
                }
                is LeadSubmissionResult.Failure -> {
                    _formState.update {
                        it.copy(isSubmitting = false, snackbarMessage = result.message)
                    }
                }
            }
        }
    }

    fun deleteSavedLead(id: Long) {
        viewModelScope.launch {
            repository.deleteLead(id)
        }
    }

    fun clearSnackbar() {
        _formState.update { it.copy(snackbarMessage = null) }
    }

    class Factory(private val repository: LeadRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ClearFlowViewModel(repository) as T
        }
    }
}
