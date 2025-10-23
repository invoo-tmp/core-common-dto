package com.example.cpay.common.dto

// ENTITY_MAPPER: import com.example.cpay.model.transaction.PaymentProvider
import java.time.ZonedDateTime

/**
 * Request DTO for creating/updating a payment provider
 */
data class PaymentProviderRequest(
    val name: String,
    val code: String,
    val iconUrl: String? = null,
    val apiKey: String? = null,
    val secretKey: String? = null,
    val webhookSecret: String? = null,
    val baseUrl: String? = null,
    val sandboxMode: Boolean = false,
    val supportedCurrencies: Set<String> = emptySet(),
    val configurationDetails: String? = null,
    val requiredInputFieldsConfig: List<PaymentInputFieldDto>? = null,
    val requiredInputFieldsConfigDeposit: List<PaymentInputFieldDto>? = null,
    val transactionFeeModel: String? = null,
    val apiVersion: String? = null,
    val active: Boolean = true,
    val supportsWithdrawal: Boolean = false,
    val supportsHostToHost: Boolean = false,
    val threedsCallbackUrl: String? = null,
    val hostToHostConfig: String? = null
)

/**
 * Response DTO for payment provider data
 */
data class PaymentProviderResponse(
    val id: Long,
    val name: String,
    val code: String,
    val iconUrl: String?,
    val baseUrl: String?,
    val sandboxMode: Boolean,
    val supportedCurrencies: Set<String>,
    val requiredInputFields: List<PaymentInputFieldDto>?,
    val requiredInputFieldsDeposit: List<PaymentInputFieldDto>?,
    val transactionFeeModel: String?,
    val apiVersion: String?,
    val active: Boolean,
    val supportsWithdrawal: Boolean,
    val supportsHostToHost: Boolean = false,
    val type: String? = null,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime
)

/**
 * Simple DTO for payment provider in lists/selections
 */
data class PaymentProviderSummary(
    val id: Long,
    val name: String,
    val code: String,
    val iconUrl: String?,
    val active: Boolean,
    val supportedCurrencies: Set<String>,
    val supportsWithdrawal: Boolean,
    val hasRequiredInputFields: Boolean,
    val hasDepositInputFields: Boolean,
    val supportsHostToHost: Boolean = false
)