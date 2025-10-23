package com.example.cpay.common.dto

import com.example.cpay.common.dto.common.BillingInfo
import com.example.cpay.model.transaction.PaymentProvider
import com.example.cpay.model.transaction.Transaction
import com.example.cpay.model.transaction.TransactionStatus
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
    
    companion object {
        /**
         * Convert Transaction and available providers to WithdrawalResponseDto
         */
        fun fromTransaction(
            transaction: Transaction,
            availableProviders: List<PaymentProvider>? = null
        ): WithdrawalResponseDto {
            val formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME
            
            return WithdrawalResponseDto(
                transactionId = transaction.transactionId,
                status = transaction.status.name,
                amount = transaction.amount,
                currency = transaction.currency,
                createdAt = transaction.createdAt.format(formatter),
                lastUpdated = transaction.updatedAt.format(formatter),
                availableProviders = availableProviders?.map { mapProviderToInfo(it) },
                selectedProvider = transaction.paymentProvider?.let { mapProviderToInfo(it) },
                errorCode = transaction.errorCode,
                errorMessage = transaction.errorMessage,
                estimatedProcessingTime = getEstimatedProcessingTime(transaction),
                estimatedFees = calculateEstimatedFees(transaction)
            )
        }
        
        /**
         * Map PaymentProvider entity to ProviderInfo DTO
         */
        private fun mapProviderToInfo(provider: PaymentProvider): ProviderInfo {
            return ProviderInfo(
                id = provider.id ?: 0,
                name = provider.name,
                code = provider.code,
                supportedCurrencies = provider.supportedCurrencies,
                processingTimeDescription = getProcessingTimeDescription(provider),
                feeDescription = getFeeDescription(provider),
                supportedWithdrawalMethods = getSupportedWithdrawalMethods(provider),
                requiresVerification = requiresVerification(provider)
            )
        }
        
        /**
         * Get estimated processing time for a transaction
         */
        private fun getEstimatedProcessingTime(transaction: Transaction): String? {
            // This would be based on the provider's configuration and transaction details
            // Placeholder implementation
            return when (transaction.status) {
                TransactionStatus.WITHDRAWAL_INITIATED -> "1-3 business days"
                TransactionStatus.PAYOUT_PROCESSING -> "24-48 hours"
                else -> null
            }
        }
        
        /**
         * Calculate estimated fees for a transaction
         */
        private fun calculateEstimatedFees(transaction: Transaction): BigDecimal? {
            // Placeholder implementation
            // In a real implementation, this would calculate based on provider fee structure
            return BigDecimal("2.50")
        }
        
        /**
         * Get processing time description for a provider
         */
        private fun getProcessingTimeDescription(provider: PaymentProvider): String? {
            // Placeholder implementation
            return when (provider.code) {
                "TKC_H2H" -> "1-3 business days"
                "paypal" -> "Instant to 24 hours"
                else -> "2-5 business days"
            }
        }
        
        /**
         * Get fee description for a provider
         */
        private fun getFeeDescription(provider: PaymentProvider): String? {
            // Placeholder implementation
            return when (provider.code) {
                "TKC_H2H" -> "2.9% + $0.30"
                "paypal" -> "2.5% - 3.5%"
                else -> "Varies by transaction amount"
            }
        }
        
        /**
         * Get supported withdrawal methods for a provider
         */
        private fun getSupportedWithdrawalMethods(provider: PaymentProvider): List<String>? {
            // Placeholder implementation
            return when (provider.code) {
                "TKC_H2H" -> listOf("card", "bank_transfer")
                "paypal" -> listOf("paypal_balance", "bank_transfer", "card")
                else -> listOf("bank_transfer")
            }
        }
        
        /**
         * Check if a provider requires verification
         */
        private fun requiresVerification(provider: PaymentProvider): Boolean {
            // Placeholder implementation
            return provider.code != "test"
        }
    }
}