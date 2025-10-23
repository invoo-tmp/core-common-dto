package com.example.cpay.common.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

/**
 * Data Transfer Object for payment provider selection form submission
 */
class ProviderSelectionDto {

    /**
     * Request DTO for selecting a payment provider
     */
    data class Request(
        @field:NotBlank(message = "Payment ID is required")
        @field:Pattern(
            regexp = "^PM_[a-zA-Z0-9_-]+$",
            message = "Invalid payment ID format"
        )
        val paymentId: String,

        @field:NotBlank(message = "Provider code is required")
        @field:Size(min = 2, max = 50, message = "Provider code must be between 2 and 50 characters")
        @field:Pattern(
            regexp = "^[A-Z][A-Z0-9_]*$",
            message = "Provider code must start with a letter and contain only uppercase letters, numbers, and underscores"
        )
        val providerCode: String
    )

    /**
     * Response DTO for payment provider selection
     */
    data class Response(
        val paymentId: String,
        val providerCode: String,
        val redirectUrl: String,
        val status: String = "SUCCESS"
    )
}