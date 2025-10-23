package com.example.cpay.common.dto

import com.example.cpay.model.transaction.TransactionStatus
import com.example.cpay.model.transaction.TransactionType
import com.fasterxml.jackson.annotation.JsonInclude
import java.math.BigDecimal
import java.time.ZonedDateTime

/**
 * Data Transfer Object for transaction notifications sent to external systems.
 * This class represents the payload structure sent in webhook notifications
 * when a transaction's status changes.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
data class TransactionNotificationPayload(
    // Core transaction identifiers
    val transactionId: String,
    val externalId: String? = null,
    val paymentId: String? = null,
    
    // Transaction type and status
    val type: TransactionType,
    val status: TransactionStatus,
    
    // Financial details
    val amount: BigDecimal,
    val currency: String,
    val description: String? = null,
    
    // Customer information
    val customerEmail: String? = null,
    val customerName: String? = null,
    
    // Payment method information
    val paymentMethod: String? = null,
    val paymentProvider: String? = null,
    val providerReference: String? = null,
    
    // Card information (if applicable)
    val cardLastFour: String? = null,
    val cardBrand: String? = null,
    val cardBin: String? = null,
    
    // Error details (if applicable)
    val errorCode: String? = null,
    val errorMessage: String? = null,
    
    // Billing information
    val billingAddress: String? = null,
    val billingCity: String? = null,
    val billingState: String? = null,
    val billingPostalCode: String? = null,
    val billingCountry: String? = null,
    
    // Timestamps in ISO 8601 format
    val createdAt: String,
    val updatedAt: String,
    val completedAt: String? = null,
    
    // Additional metadata
    val metadata: Map<String, String>? = null,
    
    // Additional data (for special events like cancellation)
    val additionalData: Map<String, Any>? = null,
    
    // Cashier session UUID (if transaction was created through cashier)
    val cashierSessionId: String? = null,
    
    // Event information
    var eventType: String = "transaction.status.updated",
    val eventTimestamp: String,
    
    // Webhook logs from payment providers (raw format)
    val webhookLogs: List<WebhookLogDto>? = null
)