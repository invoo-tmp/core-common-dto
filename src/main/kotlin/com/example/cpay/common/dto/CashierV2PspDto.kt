package com.example.cpay.common.dto

import com.fasterxml.jackson.annotation.JsonInclude
import java.math.BigDecimal

/**
 * DTOs for Cashier V2 Payment Service Provider configuration
 */

@JsonInclude(JsonInclude.Include.NON_NULL)
data class CashierV2PspConfigDto(
    val deposit: CashierV2ModeConfig,
    val withdrawal: CashierV2ModeConfig,
    val providers: Map<String, CashierV2ProviderDto>
)

data class CashierV2ModeConfig(
    val categories: Map<String, CashierV2Category>,
    val recommended: List<String>? = null // List of recommended provider IDs
)

data class CashierV2Category(
    val title: String,
    val providers: List<String>
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class CashierV2ProviderDto(
    val id: Long? = null,
    val name: String,
    val type: String,
    val limits: CashierV2Limits,
    val quickAmounts: List<BigDecimal>? = null,
    val logo: CashierV2Logo,
    val paymentFlow: String,
    val bankDetails: CashierV2BankDetails? = null,
    val cryptoDetails: CashierV2CryptoDetails? = null,
    val redirectUrl: String? = null,
    val apmFields: List<String>? = null,
    val requiredFields: List<String>? = null,
    val dynamicFields: List<CashierV2DynamicField>? = null,
    val dynamicFieldsDeposit: List<CashierV2DynamicField>? = null
)

data class CashierV2Limits(
    val min: BigDecimal,
    val max: BigDecimal,
    val currency: String? = null
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class CashierV2Logo(
    val type: String, // "text", "icon", "symbol"
    val content: String? = null,
    val svg: String? = null,
    val className: String? = null,
    val style: String? = null
)

data class CashierV2BankDetails(
    val bankName: String,
    val accountNumber: String,
    val accountHolder: String
)

data class CashierV2CryptoDetails(
    val currency: String,
    val network: String,
    val address: String? = null
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class CashierV2DynamicField(
    val fieldName: String,
    val label: String,
    val fieldType: String,  // TEXT, EMAIL, NUMBER, DATE, SELECT, CHECKBOX
    val required: Boolean = true,
    val placeholder: String? = null,
    val validationRegex: String? = null,
    val minLength: Int? = null,
    val maxLength: Int? = null,
    val options: List<CashierV2FieldOption>? = null,
    val group: String? = null,  // CARD_DETAILS, CUSTOMER_DETAILS, BILLING_ADDRESS
    val secure: Boolean = false  // For sensitive fields like CVV
)

data class CashierV2FieldOption(
    val value: String,
    val label: String
)

// NOTE: Mapper functions for CashierV2 have been moved to core_base
// See: com.example.cpay.mapper.CashierV2Mapper for entity-to-DTO conversion methods
