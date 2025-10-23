package com.example.cpay.common.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class LoginRequest(
    @field:NotBlank(message = "Username is required")
    val username: String,
    
    @field:NotBlank(message = "Password is required")
    val password: String
)

data class RegisterRequest(
    @field:NotBlank(message = "Username is required")
    @field:Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
    val username: String,
    
    @field:NotBlank(message = "Password is required")
    @field:Size(min = 6, message = "Password must be at least 6 characters")
    val password: String,
    
    @field:NotBlank(message = "Email is required")
    @field:Email(message = "Email should be valid")
    val email: String,
    
    val firstName: String? = null,
    
    val lastName: String? = null
)

data class JwtResponse(
    val token: String,
    val tokenType: String = "Bearer",
    val id: Long,
    val username: String,
    val email: String?
)

data class ApiResponse(
    val status: String = "SUCCESS",
    val code: String? = null,
    val message: String,
    val data: Any? = null
)

enum class ResponseStatus {
    SUCCESS, ERROR
}