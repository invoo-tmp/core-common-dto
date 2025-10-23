package com.example.cpay.common.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.ZonedDateTime

/**
 * Data Transfer Objects for Customer Analytics
 */
class CustomerAnalyticsModels {

    /**
     * DTO for unique customer counts
     */
    @Schema(description = "Unique customer counts from successful transactions")
    data class UniqueCustomerCountResponse(
        @Schema(description = "Total unique customers", example = "215")
        val totalUniqueCustomers: Long,

        @Schema(description = "New customers (first transaction in the period)", example = "58")
        val newCustomers: Long,

        @Schema(description = "Returning customers", example = "157")
        val returningCustomers: Long,

        @Schema(description = "New customers percentage", example = "27.0")
        val newCustomerPercentage: Double,

        @Schema(description = "Returning customers percentage", example = "73.0")
        val returningCustomerPercentage: Double,

        @Schema(description = "Date range for the data")
        val dateRange: DateRange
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