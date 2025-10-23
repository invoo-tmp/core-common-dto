package com.example.cpay.common.dto

import com.example.cpay.model.transaction.TransactionProcessingType
import com.example.cpay.model.transaction.TransactionStatus
import com.example.cpay.model.transaction.TransactionType
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.*
import org.springframework.format.annotation.DateTimeFormat
import java.math.BigDecimal
import java.time.ZonedDateTime

/**
 * Data Transfer Object for filtering transactions with various criteria.
 * Used for both deposit and withdrawal transaction listings.
 */
@Schema(description = "Filter parameters for transaction searches")
data class TransactionFilterDto(
    @Schema(description = "Filter transactions by ID (partial match)")
    @field:Pattern(regexp = "^[a-zA-Z0-9-]{0,36}$", message = "Transaction ID filter must be alphanumeric and up to 36 characters")
    val transactionId: String? = null,

    @Schema(description = "Filter transactions by external ID from payment provider")
    @field:Size(max = 255, message = "External ID cannot exceed 255 characters")
    val externalId: String? = null,

    @Schema(description = "Filter transactions by statuses")
    val statuses: List<TransactionStatus>? = null,
    
    @Schema(description = "Filter transactions by types")
    val types: List<TransactionType>? = null,
    
    @Schema(description = "Filter transactions by payment provider ID")
    @field:Positive(message = "Payment provider ID must be positive")
    val paymentProviderId: Long? = null,
    
    @Schema(description = "Filter transactions created after this date/time (ISO-8601 format)")
    @field:DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    val startDate: ZonedDateTime? = null,
    
    @Schema(description = "Filter transactions created before this date/time (ISO-8601 format)")
    @field:DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    val endDate: ZonedDateTime? = null,
    
    @Schema(description = "Filter transactions with amount greater than or equal to this value")
    @field:DecimalMin(value = "0.0", message = "Minimum amount cannot be negative")
    @field:Digits(integer = 15, fraction = 4, message = "Amount must have at most 15 digits before and 4 digits after the decimal point")
    val minAmount: BigDecimal? = null,
    
    @Schema(description = "Filter transactions with amount less than or equal to this value")
    @field:DecimalMin(value = "0.01", message = "Maximum amount must be greater than 0")
    @field:Digits(integer = 15, fraction = 4, message = "Amount must have at most 15 digits before and 4 digits after the decimal point")
    val maxAmount: BigDecimal? = null,
    
    @Schema(description = "Filter transactions by currency (ISO 4217 code)")
    @field:Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter ISO currency code")
    val currency: String? = null,
    
    @Schema(description = "Filter transactions by payment method")
    @field:Size(max = 50, message = "Payment method cannot exceed 50 characters")
    val paymentMethod: String? = null,
    
    @Schema(description = "Filter transactions by customer email")
    @field:Email(message = "Invalid email format")
    @field:Size(max = 255, message = "Email cannot exceed 255 characters")
    val customerEmail: String? = null,
    
    @Schema(description = "Filter transactions by customer name (partial match)")
    @field:Size(max = 255, message = "Customer name cannot exceed 255 characters")
    val customerName: String? = null,
    
    @Schema(description = "Filter transactions by customer ID")
    @field:Pattern(regexp = "^[a-zA-Z0-9_-]{1,50}$", message = "Customer ID must be alphanumeric and between 1-50 characters")
    val customerId: String? = null,

    @Schema(description = "Filter transactions by customer ID")
    @field:Pattern(regexp = "^[a-zA-Z0-9_-]{1,50}$", message = "Customer ID must be alphanumeric and between 1-50 characters")
    val platformCustomerId: String? = null,

    @Schema(description = "Filter transactions by billing country (ISO 3166-1 alpha-2)")
    @field:Pattern(regexp = "^[A-Z]{2}$", message = "Country must be a 2-letter ISO country code")
    val billingCountry: String? = null,
    
    @Schema(description = "Filter transactions that have errors")
    val hasError: Boolean? = null,
    
    @Schema(description = "Filter transactions by processing type (AUTO or MANUAL)")
    val processingType: TransactionProcessingType? = null,
    
    @Schema(description = "Filter transactions by page number (0-based)")
    @field:Min(value = 0, message = "Page number cannot be negative")
    val page: Int = 0,
    
    @Schema(description = "Number of transactions per page")
    @field:Min(value = 1, message = "Page size must be at least 1")
    @field:Max(value = 100, message = "Page size cannot exceed 100")
    val size: Int = 20,
    
    @Schema(description = "Sort field (e.g., 'createdAt', 'amount')")
    @field:Pattern(regexp = "^[a-zA-Z_]{1,50}$", message = "Sort field must contain only letters and underscores")
    val sort: String = "createdAt",
    
    @Schema(description = "Sort direction ('asc' or 'desc')")
    @field:Pattern(regexp = "^(asc|desc)$", message = "Sort direction must be 'asc' or 'desc'")
    val direction: String = "desc"
) {
    /**
     * Validate that if both minAmount and maxAmount are provided, minAmount is less than or equal to maxAmount
     */
    fun validate(): List<String> {
        val errors = mutableListOf<String>()
        
        // Validate amount range if both are provided
        if (minAmount != null && maxAmount != null && minAmount > maxAmount) {
            errors.add("Minimum amount cannot be greater than maximum amount")
        }
        
        // Validate date range if both are provided
        if (startDate != null && endDate != null && startDate.isAfter(endDate)) {
            errors.add("Start date cannot be after end date")
        }
        
        return errors
    }
}