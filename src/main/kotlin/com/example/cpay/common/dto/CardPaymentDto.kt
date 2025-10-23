package com.example.cpay.common.dto

import com.fasterxml.jackson.annotation.JsonIgnore
import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.*
import java.time.Instant

// Request DTOs

data class CardPaymentRequest(
    @field:NotBlank(message = "Card number is required")
    @field:Pattern(
        regexp = "^[0-9]{13,19}$",
        message = "Invalid card number format"
    )
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    val cardNumber: String,
    
    @field:Min(1, message = "Invalid expiry month")
    @field:Max(12, message = "Invalid expiry month")
    val expiryMonth: Int,
    
    @field:Min(2024, message = "Card has expired")
    @field:Max(2099, message = "Invalid expiry year")
    val expiryYear: Int,
    
    @field:NotBlank(message = "CVV is required")
    @field:Pattern(
        regexp = "^[0-9]{3,4}$",
        message = "Invalid CVV format"
    )
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    val cvv: String,
    
    val cardholderName: String? = null,
    val billingAddress: BillingAddress? = null,
    
    // For saved cards
    val saveCard: Boolean = false,
    val savedCardToken: String? = null
)

data class BillingAddress(
    val addressLine1: String,
    val addressLine2: String? = null,
    val city: String,
    val state: String? = null,
    val postalCode: String,
    @field:Size(min = 2, max = 3, message = "Country must be a 2 or 3-letter ISO code")
    @field:Pattern(regexp = "^[A-Za-z]{2,3}$", message = "Country must be a 2 or 3-letter ISO code")
    val country: String
)

// Response DTOs

data class CardPaymentResponse(
    val status: PaymentStatus,
    val transactionId: String,
    val threeDSUrl: String? = null,
    val message: String? = null,
    val cardToken: String? = null,
    val cardLastFour: String? = null,
    val cardBrand: String? = null,
    val redirectUrl: String? = null,
    val redirectMethod: String? = null,
    val redirectParams: Map<String, String>? = null
)

data class ThreeDSCallbackRequest(
    val transactionId: String,
    val status: String,
    val authenticationValue: String? = null,
    val eci: String? = null,
    val cavv: String? = null,
    val dsTransactionId: String? = null,
    val providerData: Map<String, Any> = emptyMap()
)

// WebSocket DTOs

data class PaymentStatusUpdate(
    val transactionId: String,
    val status: PaymentStatus,
    val timestamp: Instant = Instant.now(),
    val message: String? = null,
    val data: Map<String, Any> = emptyMap()
)

// Enums

enum class PaymentStatus {
    PENDING,
    PROCESSING,
    REQUIRES_3DS,
    REQUIRES_ACTION,
    AWAITING_3DS,
    SUCCESS,
    COMPLETED,
    FAILED,
    CANCELLED,
    EXPIRED
}

enum class ThreeDSStatus {
    NOT_REQUIRED,
    INITIATED,
    CHALLENGE_REQUIRED,
    AUTHENTICATED,
    FAILED,
    BYPASSED
}

// Internal DTOs

data class CardPaymentData(
    val cardNumber: String, // Should be encrypted
    val expiryMonth: Int,
    val expiryYear: Int,
    val cvv: String, // Should be encrypted
    val amount: java.math.BigDecimal,
    val currency: String,
    val transactionId: String,
    val cardholderName: String? = null,
    val billingAddress: BillingAddress? = null,
    val merchantId: Long,
    val customerEmail: String? = null,
    val customerPhone: String? = null,
    val ipAddress: String? = null,
    val userAgent: String? = null,
    // Additional customer fields for provider requirements
    val customerFirstName: String? = null,
    val customerLastName: String? = null,
    val customerId: String? = null
)

// Payment Result

open class PaymentResult {
    data class Success(
        val paymentId: String,
        val authCode: String,
        val cardToken: String? = null,
        val cardLastFour: String? = null,
        val cardBrand: String? = null
    ) : PaymentResult()
    
    data class Requires3DS(
        val paymentId: String,
        val threeDSUrl: String,
        val threeDSVersion: String? = null,
        val challengeData: Map<String, Any> = emptyMap()
    ) : PaymentResult()
    
    data class Failed(
        val reason: String,
        val code: String,
        val providerMessage: String? = null,
        val declineCode: String? = null
    ) : PaymentResult()
}

// Validation result

data class CardValidationResult(
    val isValid: Boolean,
    val cardBrand: String? = null,
    val errors: List<String> = emptyList()
)

// Saved card DTO

data class SavedCardDto(
    val token: String,
    val lastFour: String,
    val brand: String,
    val expiryMonth: Int,
    val expiryYear: Int,
    val isDefault: Boolean = false
)