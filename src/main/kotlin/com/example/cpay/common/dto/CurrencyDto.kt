package com.example.cpay.common.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.math.BigDecimal
import java.time.LocalDate

/**
 * DTOs for currency conversion operations
 */
object CurrencyDto {
    
    /**
     * Request for currency conversion operations
     */
    data class ConversionRequest(
        val amount: BigDecimal,
        val from: String,
        val to: String
    )
    
    /**
     * Response for currency conversion operations
     */
    data class ConversionResponse(
        val amount: BigDecimal,
        val convertedAmount: BigDecimal,
        val fromCurrency: String,
        val toCurrency: String,
        val rate: BigDecimal,
        val date: LocalDate
    )
    
    /**
     * Response from the external currency API (Frankfurter)
     */
    data class ExternalRatesResponse(
        val amount: BigDecimal,
        @JsonProperty("base") val baseCurrency: String,
        val date: String,
        val rates: Map<String, BigDecimal>
    )
    
    /**
     * Response with supported currencies
     */
    data class SupportedCurrenciesResponse(
        val currencies: List<String>
    )
}