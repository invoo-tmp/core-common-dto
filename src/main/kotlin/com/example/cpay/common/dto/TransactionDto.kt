package com.example.cpay.common.dto

import com.example.cpay.common.dto.common.BillingInfo
import com.example.cpay.model.Merchant
import com.example.cpay.model.transaction.OutgoingHookLog
import com.example.cpay.model.transaction.PaymentProvider
import com.example.cpay.model.transaction.Transaction
import com.example.cpay.model.transaction.TransactionProcessingType
import com.example.cpay.model.transaction.TransactionStatus
import com.example.cpay.model.transaction.TransactionType
import com.example.cpay.model.transaction.WebhookLog
import com.fasterxml.jackson.annotation.JsonInclude
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.*
import org.springframework.data.domain.Page
import java.math.BigDecimal
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

/**
 * Data Transfer Objects for Transaction operations
 */
class TransactionDto {
    
    /**
     * DTO for WebhookLog information
     */
    @Schema(description = "Information about a webhook received from a payment provider")
    data class WebhookLogDto(
        @Schema(description = "Webhook log ID")
        val id: Long,
        
        @Schema(description = "Name of the payment provider that sent the webhook")
        val providerName: String,
        
        @Schema(description = "Status reported in the webhook")
        val status: String,
        
        @Schema(description = "External transaction ID from the provider")
        val externalId: String?,
        
        @Schema(description = "Summarized version of the webhook payload")
        val payloadSummary: String,
        
        @Schema(description = "Error code if webhook processing failed")
        val errorCode: String?,
        
        @Schema(description = "Error message if webhook processing failed")
        val errorMessage: String?,
        
        @Schema(description = "Whether the webhook was processed successfully")
        val processingSuccess: Boolean,
        
        @Schema(description = "Additional processing message")
        val processingMessage: String?,
        
        @Schema(description = "When the webhook was received")
        val createdAt: String
    )
    
    /**
     * DTO for OutgoingHookLog information
     */
    @Schema(description = "Information about an outgoing webhook notification sent to a merchant")
    data class OutgoingHookLogDto(
        @Schema(description = "Outgoing hook log ID")
        val id: Long,
        
        @Schema(description = "URL where the notification was sent")
        val hookUrl: String,
        
        @Schema(description = "Transaction status that was sent in the notification")
        val statusSent: String,
        
        @Schema(description = "Summarized version of the payload that was sent")
        val payloadSummary: String,
        
        @Schema(description = "When the notification attempt was made")
        val attemptTimestamp: String,
        
        @Schema(description = "HTTP status code received from the merchant's endpoint")
        val responseStatusCode: Int?,
        
        @Schema(description = "Response body received from the merchant's endpoint")
        val responseBody: String?,
        
        @Schema(description = "Whether the notification was successful")
        val success: Boolean,
        
        @Schema(description = "Number of retry attempts made")
        val retryCount: Int,
        
        @Schema(description = "When the next retry is scheduled (for failed notifications)")
        val nextRetryAt: String?,
        
        @Schema(description = "Error message if notification failed")
        val errorMessage: String?
    )
    
    /**
     * Advanced search request DTO for additional filtering options
     */
    @Schema(description = "Advanced search parameters for transactions")
    data class AdvancedSearchRequest(
        @Schema(description = "Start date for date range search (ISO-8601 format)")
        val startDate: ZonedDateTime,
        
        @Schema(description = "End date for date range search (ISO-8601 format)")
        val endDate: ZonedDateTime,
        
        @Schema(description = "Transaction statuses to include")
        val statuses: List<TransactionStatus>? = null,
        
        @Schema(description = "Transaction types to include")
        val types: List<TransactionType>? = null,
        
        @Schema(description = "Currency code filter (ISO 4217)")
        @field:Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter ISO currency code")
        val currency: String? = null,
        
        @Schema(description = "Minimum amount filter")
        @field:DecimalMin(value = "0.0", message = "Minimum amount cannot be negative")
        @field:Digits(integer = 15, fraction = 4, message = "Amount must have at most 15 digits before and 4 digits after the decimal point")
        val minAmount: BigDecimal? = null,
        
        @Schema(description = "Maximum amount filter")
        @field:DecimalMin(value = "0.01", message = "Maximum amount must be greater than 0")
        @field:Digits(integer = 15, fraction = 4, message = "Amount must have at most 15 digits before and 4 digits after the decimal point")
        val maxAmount: BigDecimal? = null,
        
        @Schema(description = "Payment method filter")
        @field:Size(max = 50, message = "Payment method cannot exceed 50 characters")
        val paymentMethod: String? = null,
        
        @Schema(description = "Customer email filter")
        @field:Email(message = "Invalid email format")
        @field:Size(max = 255, message = "Email cannot exceed 255 characters")
        val customerEmail: String? = null,
        
        @Schema(description = "Customer ID filter")
        @field:Pattern(regexp = "^[a-zA-Z0-9_-]{1,50}$", message = "Customer ID must be alphanumeric and between 1-50 characters")
        val customerId: String? = null,
        
        @Schema(description = "Payment provider ID filter")
        @field:Positive(message = "Payment provider ID must be positive")
        val paymentProviderId: Long? = null,
        
        @Schema(description = "Only include transactions with errors")
        val hasErrors: Boolean? = null,
        
        @Schema(description = "Page number (0-based)")
        @field:Min(value = 0, message = "Page number cannot be negative")
        val page: Int = 0,
        
        @Schema(description = "Page size")
        @field:Min(value = 1, message = "Page size must be at least 1")
        @field:Max(value = 100, message = "Page size cannot exceed 100")
        val size: Int = 20,
        
        @Schema(description = "Sort field")
        @field:Pattern(regexp = "^[a-zA-Z_]{1,50}$", message = "Sort field must contain only letters and underscores")
        val sort: String = "createdAt",
        
        @Schema(description = "Sort direction ('asc' or 'desc')")
        @field:Pattern(regexp = "^(asc|desc)$", message = "Sort direction must be 'asc' or 'desc'")
        val direction: String = "desc"
    ) {
        fun validate(): List<String> {
            val errors = mutableListOf<String>()
            
            // Validate date range
            if (startDate.isAfter(endDate)) {
                errors.add("Start date cannot be after end date")
            }
            
            // Validate amount range if both are provided
            if (minAmount != null && maxAmount != null && minAmount > maxAmount) {
                errors.add("Minimum amount cannot be greater than maximum amount")
            }
            
            return errors
        }
    }

    /**
     * Request DTO for creating a new payment transaction
     */
    data class CreateRequest(
        @field:Size(min = 2, max = 50, message = "Provider code must be between 2 and 50 characters")
        @field:Pattern(regexp = "^[A-Z][A-Z0-9_]*$", message = "Provider code must start with a letter and contain only uppercase letters, numbers, and underscores")
        val providerCode: String? = null, // Optional payment provider code

        @field:NotNull(message = "Amount is required")
        @field:DecimalMin(value = "0.01", message = "Amount must be greater than 0")
        @field:DecimalMax(value = "999999999999999.9999", message = "Amount exceeds maximum allowed value")
        @field:Digits(integer = 15, fraction = 4, message = "Amount must have at most 15 digits before and 4 digits after the decimal point")
        val amount: BigDecimal,

        @field:NotBlank(message = "Currency is required")
        @field:Size(min = 3, max = 3, message = "Currency must be a 3-letter ISO currency code")
        @field:Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter ISO currency code")
        val currency: String,

        @field:Size(max = 255, message = "Description cannot exceed 255 characters")
        @field:Pattern(regexp = "^[^<>]*$", message = "Description cannot contain HTML tags")
        val description: String? = null,

        @field:NotBlank(message = "Customer email is required")
        @field:Email(message = "Invalid email format")
        @field:Size(max = 255, message = "Email cannot exceed 255 characters")
        val customerEmail: String,

        @field:Size(max = 255, message = "Customer name cannot exceed 255 characters")
        @field:Pattern(regexp = "^[^<>]*$", message = "Customer name cannot contain HTML tags")
        val customerName: String? = null,

        @field:Size(max = 1024, message = "Return URL cannot exceed 1024 characters")
        @field:Pattern(regexp = "^https?://.*", message = "Return URL must start with http:// or https://")
        val returnUrl: String? = null,

        @field:Size(max = 1024, message = "Cancel URL cannot exceed 1024 characters")
        @field:Pattern(regexp = "^https?://.*", message = "Cancel URL must start with http:// or https://")
        val cancelUrl: String? = null,

        @field:Size(max = 1024, message = "Notification Hook URL cannot exceed 1024 characters")
        @field:Pattern(regexp = "^https?://.*", message = "Notification Hook URL must start with http:// or https://")
        val notificationHookUrl: String? = null,

        @field:Size(max = 50, message = "Payment method cannot exceed 50 characters")
        @field:Pattern(regexp = "^[a-zA-Z0-9_-]*$", message = "Payment method must contain only letters, numbers, underscores, and hyphens")
        val paymentMethod: String? = null,

        @field:Valid
        @Schema(description = "Billing information for the transaction")
        val billingInfo: com.example.cpay.dto.common.BillingInfo? = null,

        @field:NotBlank(message = "Payment page theme is required")
        @field:Pattern(regexp = "^(light|dark|system)$", message = "Payment page theme must be 'light', 'dark', or 'system'")
        val paymentPageTheme: String = "light",

        @field:Size(max = 50, message = "Metadata cannot contain more than 50 entries")
        val metadata: Map<String, String>? = null,

        @field:NotBlank(message = "Customer ID is required")
        @field:Pattern(regexp = "^[a-zA-Z0-9_-]{1,50}$", message = "Customer ID must be alphanumeric and between 1-50 characters")
        val customerId: String,
        
        @field:Pattern(regexp = "^(AUTO|MANUAL)$", message = "Processing type must be either AUTO or MANUAL")
        val processingType: String = "AUTO",
    )


    /**
     * Response DTO for a created transaction with payment details
     */
    data class CreateResponse(
        val transactionId: String,
        val paymentId: String,
        val paymentUrlIframe: String,
        val paymentUrlRedirect: String,
        val expiresAt: String,
        val amount: BigDecimal,
        val currency: String,
        val status: String,
        val processingType: String,
        val p2pTransferData: P2PTransferData? = null
    )
    
    data class P2PTransferData(
        val transactionId: String,
        val status: String,
        val amount: BigDecimal,
        val currency: String,
        val beneficiary: P2PBeneficiary,
        val invoiceId: String,
        val paymentUrl: String,
        val instructions: P2PInstructions,
        val expiresAt: String,
        val webhookUrl: String?,
        val instructionsHtml: String? = null,
        val importantNotesHtml: String? = null,
        val customStyles: String? = null
    )

    data class P2PBeneficiary(
        val pan: String,
        val name: String,
        val bankName: String,
        val phone: String? = null,
        val accountNumber: String? = null,
        val countryCode: String? = null,
        val countryName: String? = null,
        val countryPhoneCode: String? = null,
        val bankMemberId: String? = null,
        val askUtr: String? = null,
        val qr: String? = null,
        val deeplink: String? = null,
        val deeplinkPhonepe: String? = null,
        val deeplinkGpay: String? = null,
        val deeplinkPaytmmp: String? = null
    )

    data class P2PInstructions(
        val steps: List<String>,
        val importantNotes: List<String>,
        val expirationMinutes: Int
    )
    
    /**
     * Detailed transaction information for listing and display
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Schema(description = "Detailed transaction information")
    data class DetailedTransactionDto(
        @Schema(description = "Unique transaction ID", example = "550e8400-e29b-41d4-a716-446655440000")
        val transactionId: String,

        @Schema(description = "External ID from payment provider", example = "ch_123456789")
        val externalId: String?,

        @Schema(description = "Transaction amount", example = "100.50")
        val amount: BigDecimal,

        @Schema(description = "Originally requested amount (for P2P transactions where actual amount may differ)", example = "100000.00")
        val requestedAmount: BigDecimal?,

        @Schema(description = "Transaction currency", example = "USD")
        val currency: String,
        
        @Schema(description = "Current status of the transaction", example = "COMPLETED")
        val status: TransactionStatus,
        
        @Schema(description = "Type of transaction", example = "PAYMENT")
        val type: TransactionType,
        
        @Schema(description = "Processing type of transaction", example = "AUTO")
        val processingType: TransactionProcessingType,
        
        @Schema(description = "Transaction description", example = "Purchase of Premium Subscription")
        val description: String?,
        
        @Schema(description = "Payment method used", example = "credit_card")
        val paymentMethod: String?,
        
        @Schema(description = "Last 4 digits of card", example = "4242")
        val cardLastFour: String?,
        
        @Schema(description = "Card brand", example = "Visa")
        val cardBrand: String?,
        
        @Schema(description = "Error code if transaction failed", example = "insufficient_funds")
        val errorCode: String?,
        
        @Schema(description = "Detailed error message", example = "The card has insufficient funds to complete the purchase")
        val errorMessage: String?,
        
        @Schema(description = "Customer email address", example = "customer@example.com")
        val customerEmail: String?,
        
        @Schema(description = "Customer name", example = "John Doe")
        val customerName: String?,
        
        @Schema(description = "Customer ID", example = "cust_12345")
        val customerId: String?,
        
        @Schema(description = "Billing country", example = "US")
        val billingCountry: String?,
        
        @Schema(description = "Payment provider information")
        val paymentProvider: PaymentProviderDto?,
        
        @Schema(description = "Merchant information")
        val merchant: MerchantDto?,
        
        @Schema(description = "Incoming webhook logs for this transaction")
        val webhookLogs: List<WebhookLogDto>?,
        
        @Schema(description = "Outgoing notification logs for this transaction")
        val outgoingHookLogs: List<OutgoingHookLogDto>?,
        
        @Schema(description = "Time the transaction was created", example = "2023-01-15T12:30:45.123Z")
        val createdAt: String,
        
        @Schema(description = "Time the transaction was last updated", example = "2023-01-15T12:35:45.123Z")
        val updatedAt: String,
        
        @Schema(description = "Time the transaction was completed", example = "2023-01-15T12:35:45.123Z")
        val completedAt: String?,
        
        @Schema(description = "Browser fingerprint information", example = "abc123def456")
        val browserFingerprint: String?,
        
        @Schema(description = "Detailed browser information as JSON", example = "{\"visitorId\":\"abc123\",\"confidence\":0.995}")
        val browserInfo: String?
    ) {
        @Schema(description = "Payment provider information")
        data class PaymentProviderDto(
            @Schema(description = "Payment provider ID", example = "1")
            val id: Long,
            
            @Schema(description = "Payment provider code", example = "TKC_H2H")
            val code: String,
            
            @Schema(description = "Payment provider name", example = "Transkacia")
            val name: String
        )
        
        @Schema(description = "Merchant information")
        data class MerchantDto(
            @Schema(description = "Merchant ID", example = "1")
            val id: Long,
            
            @Schema(description = "Merchant name", example = "Example Merchant")
            val name: String
        )
    }
    
    /**
     * Response DTO with paginated list of transactions
     */
    @Schema(description = "Paginated list of transactions with metadata")
    data class TransactionListResponse(
        @Schema(description = "List of transactions for the current page")
        val transactions: List<DetailedTransactionDto>,
        
        @Schema(description = "Pagination metadata")
        val pageInfo: PageInfo,
        
        @Schema(description = "Summary statistics for the query results")
        val summary: TransactionSummary?,
        
        @Schema(description = "Error message if the request failed")
        val error: String? = null
    ) {
        @Schema(description = "Pagination information")
        data class PageInfo(
            @Schema(description = "Current page number (0-based)", example = "0")
            val page: Int,
            
            @Schema(description = "Size of each page", example = "20")
            val size: Int,
            
            @Schema(description = "Total number of transactions matching the filter", example = "150")
            val totalElements: Long,
            
            @Schema(description = "Total number of pages", example = "8")
            val totalPages: Int,
            
            @Schema(description = "Whether this is the first page", example = "true")
            val first: Boolean,
            
            @Schema(description = "Whether this is the last page", example = "false")
            val last: Boolean,
            
            @Schema(description = "Sort field", example = "createdAt")
            val sort: String,
            
            @Schema(description = "Sort direction", example = "desc")
            val direction: String,
        )
        
        @Schema(description = "Transaction summary statistics")
        data class TransactionSummary(
            @Schema(description = "Total transaction count", example = "150")
            val count: Long,
            
            @Schema(description = "Total transaction amount", example = "12500.75")
            val totalAmount: BigDecimal,
            
            @Schema(description = "Currency of the total amount", example = "USD")
            val currency: String,
            
            @Schema(description = "Count of transactions by status")
            val statusCounts: Map<TransactionStatus, Long>
        )
    }

    /**
     * Payment provider information for filtering and display
     */
    @Schema(description = "Payment provider information for filtering")
    data class PaymentProviderInfo(
        @Schema(description = "Payment provider ID", example = "1")
        val id: Long,
        
        @Schema(description = "Payment provider code", example = "TKC_H2H")
        val code: String,
        
        @Schema(description = "Payment provider name", example = "Transkacia")
        val name: String,
        
        @Schema(description = "Payment provider description", example = "Process credit card payments globally")
        val description: String,
        
        @Schema(description = "Supported currencies", example = "[\"USD\", \"EUR\", \"GBP\"]")
        val supportedCurrencies: List<String>
    )
    
    /**
     * Available currency information for display and filtering
     */
    @Schema(description = "Available currency information")
    data class CurrencyInfo(
        @Schema(description = "Currency code", example = "USD")
        val code: String,
        
        @Schema(description = "Providers supporting this currency", example = "3")
        val providerCount: Int
    )
    
    companion object {
        private val dateTimeFormatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME
        
        /**
         * Convert Transaction to CreateResponse DTO
         */
        fun fromTransaction(
            transaction: Transaction,
            paymentId: String,
            paymentUrlIframe: String,
            paymentUrlRedirect: String,
            expiresAt: String,
            p2pTransferData: P2PTransferData? = null
        ): CreateResponse {
            return CreateResponse(
                transactionId = transaction.transactionId,
                paymentId = paymentId,
                paymentUrlIframe = paymentUrlIframe,
                paymentUrlRedirect = paymentUrlRedirect,
                expiresAt = expiresAt,
                amount = transaction.amount,
                currency = transaction.currency,
                status = transaction.status.name,
                processingType = transaction.processingType.name,
                p2pTransferData = p2pTransferData
            )
        }
        
        /**
         * Convert Transaction entity to DetailedTransactionDto
         */
        fun toDetailedDto(
            transaction: Transaction,
            webhookLogs: List<WebhookLog>? = null,
            outgoingHookLogs: List<OutgoingHookLog>? = null,
            browserInfo: String? = null
        ): DetailedTransactionDto {
            return DetailedTransactionDto(
                transactionId = transaction.transactionId,
                externalId = transaction.externalId,
                amount = transaction.amount,
                requestedAmount = transaction.getRequestedAmount(),
                currency = transaction.currency,
                status = transaction.status,
                type = transaction.type,
                processingType = transaction.processingType,
                description = transaction.description,
                paymentMethod = transaction.paymentMethod,
                cardLastFour = transaction.cardLastFour,
                cardBrand = transaction.cardBrand,
                errorCode = transaction.errorCode,
                errorMessage = transaction.errorMessage,
                customerEmail = transaction.customerEmail,
                customerName = transaction.customerName,
                customerId = transaction.customerId,
                billingCountry = transaction.billingCountry,
                paymentProvider = transaction.paymentProvider?.let { toPaymentProviderDto(it) },
                merchant = toMerchantDto(transaction.merchant),
                webhookLogs = webhookLogs?.map { toWebhookLogDto(it) },
                outgoingHookLogs = outgoingHookLogs?.map { toOutgoingHookLogDto(it) },
                createdAt = transaction.createdAt.format(dateTimeFormatter),
                updatedAt = transaction.updatedAt.format(dateTimeFormatter),
                completedAt = transaction.completedAt?.format(dateTimeFormatter),
                browserFingerprint = transaction.browserFingerprint,
                browserInfo = browserInfo
            )
        }
        
        /**
         * Convert WebhookLog entity to WebhookLogDto
         */
        private fun toWebhookLogDto(webhookLog: WebhookLog): WebhookLogDto {
            return WebhookLogDto(
                id = webhookLog.id ?: 0,
                providerName = webhookLog.providerName,
                status = webhookLog.status,
                externalId = webhookLog.externalId,
                payloadSummary = webhookLog.payloadSummary,
                errorCode = webhookLog.errorCode,
                errorMessage = webhookLog.errorMessage,
                processingSuccess = webhookLog.processingSuccess,
                processingMessage = webhookLog.processingMessage,
                createdAt = webhookLog.createdAt.format(dateTimeFormatter)
            )
        }
        
        /**
         * Convert OutgoingHookLog entity to OutgoingHookLogDto
         */
        private fun toOutgoingHookLogDto(outgoingHookLog: OutgoingHookLog): OutgoingHookLogDto {
            return OutgoingHookLogDto(
                id = outgoingHookLog.id ?: 0,
                hookUrl = outgoingHookLog.hookUrl,
                statusSent = outgoingHookLog.statusSent.name,
                payloadSummary = outgoingHookLog.payloadSummary,
                attemptTimestamp = outgoingHookLog.attemptTimestamp.format(dateTimeFormatter),
                responseStatusCode = outgoingHookLog.responseStatusCode,
                responseBody = outgoingHookLog.responseBody,
                success = outgoingHookLog.success,
                retryCount = outgoingHookLog.retryCount,
                nextRetryAt = outgoingHookLog.nextRetryAt?.format(dateTimeFormatter),
                errorMessage = outgoingHookLog.errorMessage
            )
        }
        
        /**
         * Convert Page<Transaction> to TransactionListResponse
         */
        fun toListResponse(
            page: Page<Transaction>,
            sort: String,
            direction: String,
            summary: TransactionListResponse.TransactionSummary? = null
        ): TransactionListResponse {
            return TransactionListResponse(
                transactions = page.content.map { toDetailedDto(it) },
                pageInfo = TransactionListResponse.PageInfo(
                    page = page.number,
                    size = page.size,
                    totalElements = page.totalElements,
                    totalPages = page.totalPages,
                    first = page.isFirst,
                    last = page.isLast,
                    sort = sort,
                    direction = direction
                ),
                summary = summary
            )
        }
        
        /**
         * Convert Page<Transaction> to TransactionListResponse with detailed information
         * This is used specifically for the deposit and withdrawal endpoints that include summary statistics
         */
        fun toDetailedListResponse(
            page: Page<Transaction>,
            sort: String,
            direction: String,
            summary: TransactionListResponse.TransactionSummary? = null,
            error: String? = null
        ): TransactionListResponse {
            return TransactionListResponse(
                transactions = page.content.map { toDetailedDto(it) },
                pageInfo = TransactionListResponse.PageInfo(
                    page = page.number,
                    size = page.size,
                    totalElements = page.totalElements,
                    totalPages = page.totalPages,
                    first = page.isFirst,
                    last = page.isLast,
                    sort = sort,
                    direction = direction
                ),
                summary = summary,
                error = error
            )
        }
        
        /**
         * Convert PaymentProvider entity to DTO
         */
        private fun toPaymentProviderDto(provider: PaymentProvider): DetailedTransactionDto.PaymentProviderDto {
            return DetailedTransactionDto.PaymentProviderDto(
                id = provider.id ?: 0,
                code = provider.code,
                name = provider.name
            )
        }
        
        /**
         * Convert Merchant entity to DTO
         */
        private fun toMerchantDto(merchant: Merchant): DetailedTransactionDto.MerchantDto {
            return DetailedTransactionDto.MerchantDto(
                id = merchant.id ?: 0,
                name = merchant.name
            )
        }
    }
}