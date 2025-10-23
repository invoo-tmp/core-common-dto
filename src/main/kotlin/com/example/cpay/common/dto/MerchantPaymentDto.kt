package com.example.cpay.common.dto

import jakarta.validation.Valid
import jakarta.validation.constraints.*
import java.math.BigDecimal

/**
 * DTOs for merchant host-to-host payment processing
 */
object MerchantPaymentDto {
    
    /**
     * Request for processing a card payment via merchant API
     * All transaction details (amount, currency, customer info, etc.) are retrieved from the existing transaction
     */
    data class CardPaymentRequest(
        @field:NotBlank(message = "Transaction ID is required")
        val transactionId: String,
        
        @field:Valid
        @field:NotNull(message = "Card data is required")
        val cardData: CardDataRequest,
        
        @field:Valid
        val browserInfo: BrowserInfoRequest? = null,
        
        /**
         * Optional: Override the 3DS return URL from the transaction
         */
        @field:Pattern(
            regexp = "^https?://.*",
            message = "3DS return URL must be a valid HTTP/HTTPS URL"
        )
        val threeDSReturnUrl: String? = null
    )
    
    /**
     * Card data for payment processing
     */
    data class CardDataRequest(
        @field:NotBlank(message = "Card number is required")
        @field:Pattern(
            regexp = "^[0-9]{13,19}$",
            message = "Card number must be 13-19 digits"
        )
        val cardNumber: String,
        
        @field:NotBlank(message = "Expiry month is required")
        @field:Pattern(
            regexp = "^(0[1-9]|1[0-2])$",
            message = "Expiry month must be 01-12"
        )
        val expiryMonth: String,
        
        @field:NotBlank(message = "Expiry year is required")
        @field:Pattern(
            regexp = "^[0-9]{2,4}$",
            message = "Expiry year must be 2 or 4 digits"
        )
        val expiryYear: String,
        
        @field:NotBlank(message = "CVV is required")
        @field:Pattern(
            regexp = "^[0-9]{3,4}$",
            message = "CVV must be 3-4 digits"
        )
        val cvv: String,
        
        @field:Size(max = 100, message = "Cardholder name must not exceed 100 characters")
        val cardholderName: String? = null
    )
    
    /**
     * Response after processing a card payment
     */
    data class CardPaymentResponse(
        val transactionId: String,
        val paymentId: String,
        val status: PaymentStatus,
        val amount: BigDecimal,
        val currency: String,
        val threeDSRequired: Boolean = false,
        val threeDSUrl: String? = null,
        val threeDSMethod: String? = null, // GET or POST
        val threeDSData: Map<String, String>? = null, // For POST method
        val authCode: String? = null,
        val providerReference: String? = null,
        val providerName: String? = null,
        val cardBrand: String? = null,
        val last4Digits: String? = null,
        val errorCode: String? = null,
        val errorMessage: String? = null,
        val createdAt: String
    )
    
    /**
     * Billing information for payment
     */
    data class BillingInfoRequest(
        @field:Size(max = 255, message = "Address cannot exceed 255 characters")
        val address: String? = null,
        
        @field:Size(max = 100, message = "City cannot exceed 100 characters")
        val city: String? = null,
        
        @field:Size(max = 100, message = "State cannot exceed 100 characters")
        val state: String? = null,
        
        @field:Size(max = 20, message = "Postal code cannot exceed 20 characters")
        val postalCode: String? = null,
        
        @field:Size(min = 2, max = 3, message = "Country must be a 2 or 3-letter ISO code")
        val country: String? = null,
        
        @field:Pattern(
            regexp = "^\\+?[0-9\\s\\-()]+$",
            message = "Invalid phone number format"
        )
        val phone: String? = null
    )
    
    /**
     * Browser information for 3DS 2.0 and fraud detection
     */
    data class BrowserInfoRequest(
        val userAgent: String? = null,
        val acceptHeader: String? = null,
        val language: String? = null,
        val colorDepth: Int? = null,
        val screenHeight: Int? = null,
        val screenWidth: Int? = null,
        val timezone: Int? = null,
        val javaEnabled: Boolean? = null,
        val javascriptEnabled: Boolean? = null,
        val visitorId: String? = null, // Browser fingerprint
        val ipAddress: String? = null // IP address for fraud detection
    )
    
    /**
     * Payment status enum for merchant API responses
     */
    enum class PaymentStatus {
        SUCCESS,
        REQUIRES_3DS,
        PROCESSING,
        FAILED,
        DECLINED,
        EXPIRED
    }
    
    /**
     * 3DS callback data
     */
    data class ThreeDSCallbackRequest(
        val transactionId: String,
        val md: String? = null,
        val paRes: String? = null,
        val threeDSSessionData: String? = null,
        val cRes: String? = null
    )
    
    /**
     * Request to check payment status
     */
    data class PaymentStatusRequest(
        val transactionId: String
    )
    
    /**
     * Detailed payment status response
     */
    data class PaymentStatusResponse(
        val transactionId: String,
        val paymentId: String,
        val status: PaymentStatus,
        val amount: BigDecimal,
        val currency: String,
        val providerReference: String? = null,
        val authCode: String? = null,
        val cardBrand: String? = null,
        val last4Digits: String? = null,
        val errorCode: String? = null,
        val errorMessage: String? = null,
        val metadata: Map<String, String>? = null,
        val createdAt: String,
        val updatedAt: String,
        val completedAt: String? = null
    )
}