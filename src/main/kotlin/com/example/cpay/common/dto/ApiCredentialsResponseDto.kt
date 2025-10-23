package com.example.cpay.common.dto

/**
 * Response DTO for API credentials update operation
 */
data class ApiCredentialsResponseDto(
    val status: String,
    val message: String,
    val providerId: Long,
    val hasApiCredentials: Boolean
)