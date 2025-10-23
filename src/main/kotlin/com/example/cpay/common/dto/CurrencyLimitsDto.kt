package com.example.cpay.common.dto

import java.math.BigDecimal

/**
 * DTO for currency-specific min/max limits configuration
 */
data class CurrencyLimitsDto(
    val minLimits: Map<String, BigDecimal>,
    val maxLimits: Map<String, BigDecimal>
) {
    init {
        // Validate that all limits are positive
        minLimits.forEach { (currency, limit) ->
            require(limit > BigDecimal.ZERO) {
                "Minimum limit for currency $currency must be positive"
            }
        }
        
        maxLimits.forEach { (currency, limit) ->
            require(limit > BigDecimal.ZERO) {
                "Maximum limit for currency $currency must be positive"
            }
        }
        
        // Validate that min is less than max for each currency
        minLimits.forEach { (currency, minLimit) ->
            maxLimits[currency]?.let { maxLimit ->
                require(minLimit < maxLimit) {
                    "Minimum limit must be less than maximum limit for currency $currency"
                }
            }
        }
    }
    
    /**
     * Get minimum limit for a specific currency
     * Returns null if currency is not configured
     */
    fun getMinLimitForCurrency(currency: String): BigDecimal? {
        return minLimits[currency.uppercase()]
    }
    
    /**
     * Get maximum limit for a specific currency
     * Returns null if currency is not configured
     */
    fun getMaxLimitForCurrency(currency: String): BigDecimal? {
        return maxLimits[currency.uppercase()]
    }
    
    /**
     * Get both min and max limits for a specific currency
     * Returns null if currency is not configured
     */
    fun getLimitsForCurrency(currency: String): Pair<BigDecimal, BigDecimal>? {
        val upperCurrency = currency.uppercase()
        val min = minLimits[upperCurrency]
        val max = maxLimits[upperCurrency]
        return if (min != null && max != null) {
            Pair(min, max)
        } else {
            null
        }
    }
    
    /**
     * Check if currency has configured limits
     */
    fun hasCurrency(currency: String): Boolean {
        val upperCurrency = currency.uppercase()
        return minLimits.containsKey(upperCurrency) && maxLimits.containsKey(upperCurrency)
    }
    
    /**
     * Get all configured currencies
     */
    fun getConfiguredCurrencies(): Set<String> {
        return minLimits.keys.intersect(maxLimits.keys)
    }
}

/**
 * Request DTO for updating currency limits
 */
data class UpdateCurrencyLimitsRequest(
    val currencyMinLimits: Map<String, BigDecimal>?,
    val currencyMaxLimits: Map<String, BigDecimal>?
)