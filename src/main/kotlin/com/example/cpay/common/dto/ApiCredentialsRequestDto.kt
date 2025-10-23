package com.example.cpay.common.dto

import jakarta.validation.constraints.NotBlank

/**
 * DTO for updating API credentials of a payment provider
 */
data class ApiCredentialsRequestDto(
    @field:NotBlank(message = "API key is required")
    val apiKey: String,
    
    @field:NotBlank(message = "Secret key is required")
    val secretKey: String
)