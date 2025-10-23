package com.example.cpay.common.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

/**
 * DTO for updating user profile information
 */
data class UserUpdateRequest(
    @field:Email(message = "Email should be valid")
    val email: String?,
    
    @field:Size(max = 50, message = "First name cannot exceed 50 characters")
    val firstName: String?,
    
    @field:Size(max = 50, message = "Last name cannot exceed 50 characters")
    val lastName: String?,
    
    @field:Size(max = 50, message = "Phone number cannot exceed 50 characters")
    @field:Pattern(
        regexp = "^\\+?[0-9\\s-()]{5,20}$", 
        message = "Phone number should be in a valid format"
    )
    val phoneNumber: String?
)

/**
 * DTO for user profile information response
 */
data class UserResponse(
    val id: Long,
    val username: String,
    val email: String?,
    val firstName: String?,
    val lastName: String?,
    val phoneNumber: String?,
    val roles: List<String> = emptyList()
)

/**
 * DTO for password change request
 */
data class PasswordChangeRequest(
    @field:Size(min = 6, message = "Current password must be at least 6 characters")
    val currentPassword: String,
    
    @field:Size(min = 6, message = "New password must be at least 6 characters")
    val newPassword: String
)