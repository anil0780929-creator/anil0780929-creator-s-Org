package com.clearflow.tankcare.data.repository

import android.util.Patterns
import com.clearflow.tankcare.data.local.LeadDao
import com.clearflow.tankcare.data.local.LeadEntity
import kotlinx.coroutines.flow.Flow

data class LeadFormInput(
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val location: String = "",
    val serviceType: String = "",
    val propertyType: String = "",
    val message: String = ""
)

data class LeadValidationErrors(
    val name: String? = null,
    val phone: String? = null,
    val email: String? = null,
    val location: String? = null,
    val serviceType: String? = null
) {
    val hasErrors: Boolean
        get() = name != null || phone != null || email != null || location != null || serviceType != null
}

sealed interface LeadSubmissionResult {
    data class Success(val lead: LeadEntity) : LeadSubmissionResult
    data class ValidationError(val errors: LeadValidationErrors) : LeadSubmissionResult
    data class Failure(val message: String) : LeadSubmissionResult
}

class LeadRepository(private val leadDao: LeadDao) {
    val recentLeads: Flow<List<LeadEntity>> = leadDao.getAllLeads()

    fun validate(input: LeadFormInput): LeadValidationErrors {
        val trimmedName = input.name.trim()
        val trimmedPhone = input.phone.trim()
        val trimmedEmail = input.email.trim()
        val trimmedLocation = input.location.trim()

        val nameError = if (trimmedName.length < 2) {
            "Name must be at least 2 characters"
        } else null

        val phoneError = if (trimmedPhone.length < 10) {
            "Valid phone number required"
        } else null

        val emailError = if (trimmedEmail.isNotEmpty() && !Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches()) {
            "Invalid email format"
        } else null

        val locationError = if (trimmedLocation.length < 2) {
            "Location is required"
        } else null

        val serviceError = if (input.serviceType.isBlank()) {
            "Please select a service"
        } else null

        return LeadValidationErrors(
            name = nameError,
            phone = phoneError,
            email = emailError,
            location = locationError,
            serviceType = serviceError
        )
    }

    suspend fun submitLead(input: LeadFormInput): LeadSubmissionResult {
        val errors = validate(input)
        if (errors.hasErrors) {
            return LeadSubmissionResult.ValidationError(errors)
        }

        return try {
            val entity = LeadEntity(
                name = input.name.trim(),
                phone = input.phone.trim(),
                email = input.email.trim().ifEmpty { null },
                location = input.location.trim(),
                serviceType = input.serviceType,
                propertyType = input.propertyType.ifBlank { null },
                message = input.message.trim().ifEmpty { null },
                source = "android",
                status = "saved"
            )
            val insertedId = leadDao.insertLead(entity)
            LeadSubmissionResult.Success(entity.copy(id = insertedId))
        } catch (e: Exception) {
            LeadSubmissionResult.Failure(e.message ?: "Something went wrong. Please try again.")
        }
    }

    suspend fun deleteLead(id: Long) {
        leadDao.deleteLeadById(id)
    }
}
