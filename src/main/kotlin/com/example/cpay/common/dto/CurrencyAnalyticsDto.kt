package com.example.cpay.common.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.math.BigDecimal
import java.time.ZonedDateTime

/**
 * Data Transfer Objects for Currency Analytics
 */
class CurrencyAnalyticsDto {

    /**
     * DTO for successful transaction sums by currency
     */
    @Schema(description = "Successful transaction sums by currency")
    data class SuccessfulTransactionsByCurrencyResponse(
        @Schema(description = "List of currency transaction summaries")
        val currencies: List<CurrencyTransactionSum>,
        
        @Schema(description = "Date range for the data")
        val dateRange: DateRange
    )
    
    /**
     * Currency transaction sum
     */
    @Schema(description = "Sum of successful transactions for a currency")
    data class CurrencyTransactionSum(
        @Schema(description = "Currency code", example = "USD")
        val currency: String,
        
        @Schema(description = "Transaction count", example = "157")
        val count: Long,
        
        @Schema(description = "Total sum of successful transactions", example = "12450.75")
        val sum: BigDecimal,
        
        @Schema(description = "Percentage of total volume", example = "45.2")
        val percentage: Double
    )
    
    /**
     * Date range for filtering
     */
    @Schema(description = "Date range for the data")
    data class DateRange(
        @Schema(description = "Start date", example = "2025-04-16T00:00:00Z")
        val startDate: ZonedDateTime,
        
        @Schema(description = "End date", example = "2025-05-16T23:59:59Z")
        val endDate: ZonedDateTime
    )
}