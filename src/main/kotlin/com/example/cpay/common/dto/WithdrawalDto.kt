package com.example.cpay.common.dto

import com.example.cpay.common.dto.common.BillingInfo
// ENTITY_MAPPER: import com.example.cpay.model.transaction.PaymentProvider
// ENTITY_MAPPER: import com.example.cpay.model.transaction.Transaction
import com.example.cpay.common.dto.enums.TransactionStatus
import com.fasterxml.jackson.annotation.JsonInclude
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.*
import java.math.BigDecimal
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

/**
 * Data Transfer Objects for Withdrawal operations
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
class WithdrawalDto {

    /**
     * Request DTO for initiating a withdrawal
     */
    data class WithdrawalInitiationRequestDto(
        @field:NotBlank(message = "Customer ID is required")
        @field:Pattern(regexp = "^[a-zA-Z0-9_-]{1,50}$", message = "Customer ID must be alphanumeric and between 1-50 characters")
        val customerId: String,

        @field:NotNull(message = "Amount is required")
        @field:DecimalMin(value = "0.01", message = "Amount must be greater than 0")
        @field:DecimalMax(value = "999999999999999.9999", message = "Amount exceeds maximum allowed value")
        @field:Digits(integer = 15, fraction = 4, message = "Amount must have at most 15 digits before and 4 digits after the decimal point")
        val amount: BigDecimal,

        @field:NotBlank(message = "Currency is required")
        @field:Size(min = 3, max = 3, message = "Currency must be a 3-letter ISO currency code")
        @field:Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter ISO currency code")
        val currency: String,

        @field:NotNull(message = "Billing details are required")
        @field:Valid
        @Schema(description = "Billing information for the withdrawal recipient")
        val billingDetails: BillingInfo,

        @field:Size(max = 1024, message = "Return URL cannot exceed 1024 characters")
        @field:Pattern(regexp = "^https?://.*", message = "Return URL must start with http:// or https://")
        val returnUrl: String? = null,

        @field:Size(max = 1024, message = "Notification Hook URL cannot exceed 1024 characters")
        @field:Pattern(regexp = "^https?://.*", message = "Notification Hook URL must start with http:// or https://")
        val notificationHookUrl: String? = null,

        @field:Size(max = 50, message = "Metadata cannot contain more than 50 entries")
        val metadata: Map<String, String>? = null
    )
    
    /**
     * Request DTO for withdrawal provider selection 
     */
    data class WithdrawalProviderSelectionRequestDto(
        @field:NotBlank(message = "Transaction ID is required")
        @field:Pattern(regexp = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$", message = "Invalid transaction ID format")
        val transactionId: String,

        @field:Size(min = 2, max = 50, message = "Provider code must be between 2 and 50 characters")
        @field:Pattern(regexp = "^[A-Z][A-Z0-9_]*$", message = "Provider code must start with a letter and contain only uppercase letters, numbers, and underscores")
        val providerCode: String,
        
        // Map for dynamic fields from the form
        val dynamicFields: Map<String, String>? = null,
        
        // Browser fingerprint for security and fraud prevention
        val browserFingerprint: String? = null,
        
        // Detailed browser information in JSON format for fraud analysis
        val browserInfo: String? = null,
        
        // Keep backwards compatibility for existing implementations
        @field:Valid
        val cardDetails: CardDetails? = null,
        
        @field:Valid
        val bankDetails: BankDetails? = null,
        
        @field:Valid
        val cryptoDetails: CryptoDetails? = null
    )
    
    /**
     * Card details for withdrawal (should be encrypted or tokenized)
     */
    data class CardDetails(
        @field:NotBlank(message = "Card holder name is required")
        @field:Size(min = 2, max = 100, message = "Card holder name must be between 2 and 100 characters")
        @field:Pattern(regexp = "^[a-zA-Z\\s\\-\\.,']*$", message = "Card holder name can only contain letters, spaces, and basic punctuation")
        val cardHolderName: String,
        
        // Note: In a production environment, these fields would be encrypted/tokenized
        // and would use a PCI-compliant validation approach
        @field:NotBlank(message = "Card number is required")
        @field:Pattern(regexp = "^[0-9]{13,19}$", message = "Card number must be between 13 and 19 digits")
        val cardNumber: String,
        
        @field:NotBlank(message = "Expiry month is required")
        @field:Pattern(regexp = "^(0[1-9]|1[0-2])$", message = "Expiry month must be between 01 and 12")
        val expiryMonth: String,
        
        @field:NotBlank(message = "Expiry year is required")
        @field:Pattern(regexp = "^[0-9]{2}$", message = "Expiry year must be a 2-digit number")
        val expiryYear: String
    )
    
    /**
     * Bank account details for withdrawal
     */
    data class BankDetails(
        @field:NotBlank(message = "Bank name is required")
        @field:Size(min = 2, max = 100, message = "Bank name must be between 2 and 100 characters")
        val bankName: String,
        
        @field:NotBlank(message = "Account holder name is required")
        @field:Size(min = 2, max = 100, message = "Account holder name must be between 2 and 100 characters")
        val accountHolderName: String,
        
        @field:NotBlank(message = "Account number is required")
        @field:Size(min = 5, max = 34, message = "Account number must be between 5 and 34 characters")
        @field:Pattern(regexp = "^[A-Za-z0-9]+$", message = "Account number must be alphanumeric")
        val accountNumber: String,
        
        @field:Size(min = 5, max = 34, message = "Routing number must be between 5 and 34 characters")
        @field:Pattern(regexp = "^[A-Za-z0-9]+$", message = "Routing number must be alphanumeric")
        val routingNumber: String? = null,
        
        @field:Size(min = 2, max = 34, message = "SWIFT/BIC code must be between 2 and 34 characters")
        @field:Pattern(regexp = "^[A-Za-z0-9]+$", message = "SWIFT/BIC code must be alphanumeric")
        val swiftCode: String? = null,
        
        @field:Size(min = 2, max = 34, message = "IBAN must be between 2 and 34 characters")
        @field:Pattern(regexp = "^[A-Za-z0-9]+$", message = "IBAN must be alphanumeric")
        val iban: String? = null
    )
    
    /**
     * Cryptocurrency details for withdrawal
     */
    data class CryptoDetails(
        @field:NotBlank(message = "Wallet address is required")
        @field:Size(min = 10, max = 100, message = "Wallet address must be between 10 and 100 characters")
        val walletAddress: String,
        
        @field:NotBlank(message = "Cryptocurrency type is required")
        @field:Pattern(regexp = "^(BTC|ETH|USDT|USDC|XRP|LTC|BCH)$", message = "Unsupported cryptocurrency type")
        val cryptoType: String,
        
        @field:Size(max = 100, message = "Memo/Tag cannot exceed 100 characters")
        val memoTag: String? = null
    )
    
    /**
     * Request DTO for withdrawal confirmation
     */
    data class WithdrawalConfirmationRequestDto(
        @field:NotBlank(message = "Transaction ID is required")
        @field:Pattern(regexp = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$", message = "Invalid transaction ID format")
        val transactionId: String,
        
        @field:NotBlank(message = "Confirmation code is required")
        @field:Size(min = 4, max = 10, message = "Confirmation code must be between 4 and 10 characters")
        val confirmationCode: String? = null,
        
        @field:DecimalMin(value = "0.01", message = "Modified amount must be greater than 0")
        @field:DecimalMax(value = "999999999999999.9999", message = "Modified amount exceeds maximum allowed value")
        @field:Digits(integer = 15, fraction = 4, message = "Modified amount must have at most 15 digits before and 4 digits after the decimal point")
        @Schema(description = "Optional modified withdrawal amount. Can be any amount greater than zero.")
        val modifiedAmount: BigDecimal? = null
    )

    /**
     * Request DTO for withdrawal cancellation
     */
    data class WithdrawalCancellationRequestDto(
        @field:Size(max = 500, message = "Reason cannot exceed 500 characters")
        val reason: String? = null
    )
    
    /**
     * Response DTO for withdrawal operations
     */
    data class WithdrawalResponseDto(
        val transactionId: String,
        val status: String,
        val amount: BigDecimal,
        val currency: String,
        val createdAt: String,
        val lastUpdated: String,
        val availableProviders: List<ProviderInfo>? = null,
        val selectedProvider: ProviderInfo? = null,
        val estimatedProcessingTime: String? = null,
        val estimatedFees: BigDecimal? = null,
        val errorCode: String? = null,
        val errorMessage: String? = null
    )
    
    /**
     * Provider information for withdrawal response
     */
    data class ProviderInfo(
        val id: Long,
        val name: String,
        val code: String,
        val supportedCurrencies: Set<String>,
        val processingTimeDescription: String? = null,
        val feeDescription: String? = null,
        val estimatedArrivalTime: String? = null,
        val supportedWithdrawalMethods: List<String>? = null,
        val requiresVerification: Boolean = false
    )
}