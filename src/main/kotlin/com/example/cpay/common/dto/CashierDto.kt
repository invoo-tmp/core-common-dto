package com.example.cpay.common.dto

import com.example.cpay.common.dto.common.BillingInfo
import com.example.cpay.model.transaction.PaymentProviderType
import com.fasterxml.jackson.databind.JsonNode
import jakarta.validation.constraints.*
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.UUID

// Request DTOs
data class CashierSessionInitiationRequest(
    @field:NotNull(message = "Merchant ID is required")
    val merchantId: Long,
    
    @field:NotBlank(message = "Customer ID is required")
    val customerId: String,
    
    @field:NotBlank(message = "Currency is required")
    @field:Size(min = 3, max = 3, message = "Currency must be a 3-letter code")
    val currency: String,
    
    @field:NotBlank(message = "Balance URL is required")
    @field:Pattern(regexp = "^https://.*", message = "Balance URL must use HTTPS")
    val balanceUrl: String,

    @field:NotBlank(message = "Return URL is required")
    @field:Pattern(regexp = "^https?://.*", message = "Pending URL must be a valid URL")
    val returnUrl: String,
    
    @field:NotBlank(message = "Cancel URL is required")
    @field:Pattern(regexp = "^https?://.*", message = "Cancel URL must be a valid URL")
    val cancelUrl: String,
    
    val customerDetails: BillingInfo? = null,
    
    @field:Pattern(regexp = "^[a-z]{2}-[A-Z]{2}$", message = "Locale must be in format xx-XX")
    val locale: String? = "en-US",
    
    val merchantTransactionId: String? = null,
    
    val customData: JsonNode? = null,
    
    @field:Pattern(regexp = "^(v1|v2)$", message = "Skin must be either 'v1' or 'v2'")
    val skin: String? = "v1",
    
    @field:Pattern(regexp = "^https?://.*", message = "Notification URL must be a valid URL")
    val notificationUrl: String? = null,
    
    @field:Pattern(regexp = "^[a-z]{2}(-[A-Z]{2})?$", message = "Language code must be in format 'xx' or 'xx-XX'")
    val languageCode: String = "en"
)


data class DepositRequest(
    @field:NotNull(message = "Amount is required")
    @field:Positive(message = "Amount must be positive")
    val amount: BigDecimal,
    
    @field:NotBlank(message = "Payment method is required")
    val paymentMethod: String,
    
    val savedMethodId: UUID? = null,
    
    val cardDetails: CardDetailsDto? = null,
    
    val saveCard: Boolean = false,
    
    @field:Pattern(regexp = "^[0-9]{3,4}$", message = "Invalid CVV")
    val cvv: String? = null, // CVV for saved card payments
    
    val idempotencyKey: String? = null,
    
    // Browser fingerprint fields for fraud detection
    val browserFingerprint: String? = null,
    val fingerprintRequestId: String? = null,
    val browserInfo: String? = null,
    
    // Dynamic fields collected from user during payment
    val dynamicFields: Map<String, String>? = null,
    val paymentProviderType:PaymentProviderType? = null
)

data class CardDetailsDto(
    @field:NotBlank(message = "Card number is required")
    @field:Pattern(regexp = "^[0-9]{13,19}$", message = "Invalid card number")
    val cardNumber: String,
    
    @field:NotBlank(message = "Card holder name is required")
    val cardHolderName: String,
    
    @field:NotBlank(message = "Expiry month is required")
    @field:Pattern(regexp = "^(0[1-9]|1[0-2])$", message = "Invalid expiry month")
    val expiryMonth: String,
    
    @field:NotBlank(message = "Expiry year is required")
    @field:Pattern(regexp = "^20[2-9][0-9]$", message = "Invalid expiry year")
    val expiryYear: String,
    
    @field:NotBlank(message = "CVV is required")
    @field:Pattern(regexp = "^[0-9]{3,4}$", message = "Invalid CVV")
    val cvv: String,
    
    val billingAddress: String? = null,
    val billingCity: String? = null,
    val billingState: String? = null,
    val billingPostalCode: String? = null,
    @field:Size(min = 2, max = 3, message = "Billing country must be a 2 or 3-letter ISO code")
    @field:Pattern(regexp = "^[A-Za-z]{2,3}$", message = "Billing country must be a 2 or 3-letter ISO code")
    val billingCountry: String? = null
)

data class WithdrawalRequest(
    @field:NotNull(message = "Amount is required")
    @field:Positive(message = "Amount must be positive")
    val amount: BigDecimal,
    
    @field:NotBlank(message = "Withdrawal method is required")
    val withdrawalMethod: String,
    
    val savedMethodId: UUID? = null,
    
    val bankDetails: BankDetailsDto? = null,
    
    // Dynamic fields from provider-specific forms
    val dynamicFields: Map<String, String>? = null,
    
    // The payment provider ID to identify which provider was selected
    val providerId: Long? = null,
    
    val idempotencyKey: String? = null,
    
    // Browser fingerprint fields for fraud detection
    val browserFingerprint: String? = null,
    val fingerprintRequestId: String? = null,
    val browserInfo: String? = null
)

data class BankDetailsDto(
    @field:NotBlank(message = "Account number is required")
    val accountNumber: String,
    
    @field:NotBlank(message = "Account holder name is required")
    val accountHolderName: String,
    
    val bankName: String? = null,
    
    val routingNumber: String? = null,
    
    val iban: String? = null,
    
    val swift: String? = null
)

// Response DTOs
data class CashierSessionResponse(
    val cashierUrl: String,
    val sessionId: UUID,
    val expiresAt: LocalDateTime
)

data class CustomerBalanceResponse(
    val balance: BigDecimal,
    val currency: String,
    val wageredAmount: BigDecimal? = null,
    val withdrawals: ModeRestriction? = null,
    val deposits: ModeRestriction? = null
)

data class ModeRestriction(
    val active: Boolean,
    val message: String? = null,
    val prompt: String? = null
)

data class CashierSessionDto(
    val sessionId: UUID,
    val merchantId: Long,
    val customerId: UUID,
    val currency: String,
    val balance: BigDecimal? = null,
    val status: String,
    val expiresAt: LocalDateTime,
    val createdAt: LocalDateTime
)

data class SavedPaymentMethodDto(
    val savedMethodId: UUID,
    val methodType: String,
    val maskedIdentifier: String,
    val expiryDate: String? = null,
    val cardBrand: String? = null,
    val isDefault: Boolean,
    val createdAt: LocalDateTime
)

data class TransactionHistoryDto(
    val transactionId: String,
    val merchantTransactionId: String? = null,
    val type: String,
    val amount: BigDecimal,
    val currency: String,
    val status: String,
    val paymentMethod: String,
    val createdAt: LocalDateTime,
    val completedAt: LocalDateTime? = null,
    val failureReason: String? = null
)

data class DepositResponse(
    val transactionId: String,
    val status: String,
    val amount: BigDecimal,
    val currency: String,
    val redirectUrl: String? = null,
    val message: String? = null,
    val supportsIframe: Boolean? = null,
)

data class WithdrawalResponse(
    val transactionId: String,
    val status: String,
    val amount: BigDecimal,
    val currency: String,
    val estimatedCompletionTime: LocalDateTime? = null,
    val message: String? = null
)

// WebSocket Messages
data class WebSocketMessage(
    val type: MessageType,
    val payload: Any
)

enum class MessageType {
    BALANCE_UPDATE,
    TRANSACTION_STATUS_UPDATE,
    SESSION_EXPIRY_WARNING,
    NEW_NOTIFICATION
}

data class BalanceUpdatePayload(
    val balance: BigDecimal,
    val currency: String,
    val wageredAmount: BigDecimal? = null,
    val timestamp: LocalDateTime
)

data class TransactionStatusUpdatePayload(
    val transactionId: String,
    val status: String,
    val timestamp: LocalDateTime
)

// Cashier V2 specific DTOs
data class CashierV2DepositRequest(
    @field:Positive(message = "Amount must be positive")
    val amount: BigDecimal,
    
    @field:NotBlank(message = "Payment method is required")
    val paymentMethod: String,
    
    val cardDetails: CashierV2CardDetailsDto? = null,
    
    val apmDetails: Map<String, String>? = null,
    
    val idempotencyKey: String? = null,
    
    // Browser fingerprint fields for fraud detection
    val browserFingerprint: String? = null,
    val fingerprintRequestId: String? = null,
    val browserInfo: String? = null
)

data class CashierV2CardDetailsDto(
    @field:NotBlank(message = "Card number is required")
    @field:Pattern(regexp = "^[0-9]{13,19}$", message = "Invalid card number format")
    val cardNumber: String,
    
    @field:NotBlank(message = "Card holder name is required")
    val cardHolder: String,
    
    @field:NotBlank(message = "Expiry month is required")
    @field:Pattern(regexp = "^(0[1-9]|1[0-2])$", message = "Expiry month must be 01-12")
    val expiryMonth: String,
    
    @field:NotBlank(message = "Expiry year is required")
    @field:Pattern(regexp = "^20[0-9]{2}$", message = "Invalid expiry year format")
    val expiryYear: String,
    
    @field:NotBlank(message = "CVV is required")
    @field:Pattern(regexp = "^[0-9]{3,4}$", message = "CVV must be 3-4 digits")
    val cvv: String
)

// Dynamic field collection DTOs
data class MissingFieldsResponse(
    val providerId: Long,
    val providerCode: String,
    val providerName: String,
    val missingFields: List<PaymentInputFieldDto>
)

data class DynamicFieldsRequest(
    val providerId: Long,
    val fields: Map<String, String>
)