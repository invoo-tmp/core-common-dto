package com.example.cpay.common.dto

import com.example.cpay.model.transaction.PaymentProvider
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
) {
    companion object {
        /**
         * Convert a PaymentProvider entity to a response DTO
         * 
         * @param provider The PaymentProvider entity to convert
         * @return The response DTO
         */
        fun fromEntity(provider: PaymentProvider): PaymentProviderResponse {
            return PaymentProviderResponse(
                id = provider.id ?: 0,
                name = provider.name,
                code = provider.code,
                iconUrl = provider.iconUrl,
                baseUrl = provider.baseUrl,
                sandboxMode = provider.sandboxMode,
                supportedCurrencies = provider.supportedCurrencies,
                requiredInputFields = provider.getInputFields().map { PaymentInputFieldDto.fromModel(it) },
                requiredInputFieldsDeposit = provider.getDepositInputFields().map { PaymentInputFieldDto.fromModel(it) },
                transactionFeeModel = provider.transactionFeeModel,
                apiVersion = provider.apiVersion,
                active = provider.active,
                supportsWithdrawal = provider.supportsWithdrawal,
                supportsHostToHost = provider.supportsHostToHost,
                type = provider.type.name.lowercase(),
                createdAt = provider.createdAt,
                updatedAt = provider.updatedAt
            )
        }
    }
}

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
) {
    companion object {
        /**
         * Convert a PaymentProvider entity to a summary DTO
         * 
         * @param provider The PaymentProvider entity to convert
         * @return The summary DTO
         */
        fun fromEntity(provider: PaymentProvider): PaymentProviderSummary {
            return PaymentProviderSummary(
                id = provider.id ?: 0,
                name = provider.name,
                code = provider.code,
                iconUrl = provider.iconUrl,
                active = provider.active,
                supportedCurrencies = provider.supportedCurrencies,
                supportsWithdrawal = provider.supportsWithdrawal,
                hasRequiredInputFields = provider.requiredInputFieldsConfig != null && 
                                          provider.requiredInputFieldsConfig!!.isNotBlank(),
                hasDepositInputFields = provider.requiredInputFieldsConfigDeposit != null && 
                                        provider.requiredInputFieldsConfigDeposit!!.isNotBlank(),
                supportsHostToHost = provider.supportsHostToHost
            )
        }
    }
}