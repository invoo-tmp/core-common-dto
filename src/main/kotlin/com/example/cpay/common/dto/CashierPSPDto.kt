package com.example.cpay.common.dto

import com.example.cpay.common.dto.enums.CardType
import jakarta.validation.constraints.*
import java.math.BigDecimal
import java.time.LocalDateTime

// Request DTOs
data class CreateCashierPSPRequest(
    @field:NotNull(message = "Payment provider ID is required")
    val paymentProviderId: Long,

    @field:Size(max = 255, message = "Payment provider name must not exceed 255 characters")
    val paymentProviderName: String? = null,

    @field:NotNull(message = "Priority index is required")
    @field:Min(value = 1, message = "Priority index must be at least 1")
    @field:Max(value = 100, message = "Priority index must not exceed 100")
    val priorityIndex: Int,

    @field:NotEmpty(message = "At least one card type must be supported")
    val supportedCardTypes: Set<CardType>,

    @field:NotEmpty(message = "At least one country must be supported")
    val supportedCountries: Set<@Pattern(regexp = "^[A-Z]{2}$", message = "Country code must be 2 uppercase letters") String>,

    val isActive: Boolean = true,
    val isRecommended: Boolean = false,
    val recommendedOrder: Int = 0,
    val suggestedAmounts: Map<String, List<BigDecimal>>? = null,
    val currencyMinLimits: Map<String, BigDecimal>? = null,
    val currencyMaxLimits: Map<String, BigDecimal>? = null,
    val supportedCurrencies: Set<@Pattern(regexp = "^[A-Z]{3}$", message = "Currency code must be 3 uppercase letters") String>? = null,
    val withdrawalCurrencyMinLimits: Map<String, BigDecimal>? = null,
    val withdrawalCurrencyMaxLimits: Map<String, BigDecimal>? = null
)

data class UpdateCashierPSPRequest(
    @field:Size(max = 255, message = "Payment provider name must not exceed 255 characters")
    val paymentProviderName: String? = null,

    @field:NotNull(message = "Priority index is required")
    @field:Min(value = 1, message = "Priority index must be at least 1")
    @field:Max(value = 100, message = "Priority index must not exceed 100")
    val priorityIndex: Int,

    @field:NotEmpty(message = "At least one card type must be supported")
    val supportedCardTypes: Set<CardType>,

    @field:NotEmpty(message = "At least one country must be supported")
    val supportedCountries: Set<@Pattern(regexp = "^[A-Z]{2}$", message = "Country code must be 2 uppercase letters") String>,

    val isActive: Boolean,
    val isRecommended: Boolean,
    val recommendedOrder: Int,
    val suggestedAmounts: Map<String, List<BigDecimal>>? = null,
    val currencyMinLimits: Map<String, BigDecimal>? = null,
    val currencyMaxLimits: Map<String, BigDecimal>? = null,
    val supportedCurrencies: Set<@Pattern(regexp = "^[A-Z]{3}$", message = "Currency code must be 3 uppercase letters") String>? = null,
    val withdrawalCurrencyMinLimits: Map<String, BigDecimal>? = null,
    val withdrawalCurrencyMaxLimits: Map<String, BigDecimal>? = null
)

// Response DTOs
data class CashierPSPDto(
    val id: Long,
    val merchantId: Long,
    val paymentProviderId: Long,
    val paymentProviderName: String,
    val paymentProviderCode: String,
    val paymentProviderIconUrl: String?,
    val priorityIndex: Int,
    val supportedCardTypes: Set<CardType>,
    val supportedCountries: Set<String>,
    val isActive: Boolean,
    val isRecommended: Boolean,
    val recommendedOrder: Int,
    val supportsHostToHost: Boolean,
    val supportsWithdrawal: Boolean,
    val suggestedAmounts: Map<String, List<BigDecimal>>?,
    val currencyMinLimits: Map<String, BigDecimal>?,
    val currencyMaxLimits: Map<String, BigDecimal>?,
    val supportedCurrencies: Set<String>?,
    val withdrawalCurrencyMinLimits: Map<String, BigDecimal>?,
    val withdrawalCurrencyMaxLimits: Map<String, BigDecimal>?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

data class CashierPSPListDto(
    val items: List<CashierPSPDto>,
    val totalCount: Int
)

// Request for updating only recommended status
data class UpdateRecommendedStatusRequest(
    @field:NotNull(message = "Recommended status is required")
    val isRecommended: Boolean,
    
    @field:Min(value = 0, message = "Recommended order must be non-negative")
    val recommendedOrder: Int = 0
)

// Selection response for deposit processing
data class SelectedCashierPSPDto(
    val cashierPspId: Long,
    val paymentProviderId: Long,
    val paymentProviderCode: String,
    val priorityIndex: Int
)