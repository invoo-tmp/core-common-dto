package com.example.cpay.common.dto

import java.math.BigDecimal

/**
 * DTO for suggested amounts configuration per currency
 */
data class SuggestedAmountsDto(
    val currencyAmounts: Map<String, List<BigDecimal>>
) {
    init {
        // Validate that each currency has at most 4 amounts
        currencyAmounts.forEach { (currency, amounts) ->
            require(amounts.size <= 4) {
                "Currency $currency has ${amounts.size} suggested amounts, maximum allowed is 4"
            }
            require(amounts.all { it > BigDecimal.ZERO }) {
                "All suggested amounts must be positive"
            }
        }
    }
    
    /**
     * Get suggested amounts for a specific currency
     * Returns empty list if currency is not configured
     */
    fun getAmountsForCurrency(currency: String): List<BigDecimal> {
        return currencyAmounts[currency.uppercase()] ?: emptyList()
    }
    
    /**
     * Check if currency has configured amounts
     */
    fun hasCurrency(currency: String): Boolean {
        return currencyAmounts.containsKey(currency.uppercase())
    }
}

/**
 * Request DTO for updating suggested amounts
 */
data class UpdateSuggestedAmountsRequest(
    val suggestedAmounts: Map<String, List<BigDecimal>>
)