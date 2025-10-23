package com.example.cpay.common.dto

import com.example.cpay.model.transaction.TransactionStatus
import io.swagger.v3.oas.annotations.media.Schema
import java.math.BigDecimal
import java.time.LocalDate
import java.time.ZonedDateTime

/**
 * Data Transfer Objects for the Analytics API
 */
class AnalyticsDto {

    /**
     * DTO for transaction summary
     */
    @Schema(description = "Summary of transaction metrics")
    data class TransactionSummaryResponse(
        @Schema(description = "Total sales volume data")
        val totalSalesVolume: MoneyAmount,
        
        @Schema(description = "Total withdrawal volume data")
        val totalWithdrawalVolume: MoneyAmount,
        
        @Schema(description = "Transaction count breakdown")
        val transactionCount: TransactionCount,
        
        @Schema(description = "Success rates for different transaction types")
        val successRates: SuccessRates,
        
        @Schema(description = "Average transaction values")
        val averageTransactionValue: AverageTransactionValue,
        
        @Schema(description = "Breakdown of transactions by status")
        val statusBreakdown: Map<TransactionStatus, Long>,
        
        @Schema(description = "Date range for the data")
        val dateRange: DateRange
    )
    
    /**
     * Money amount with currency
     */
    @Schema(description = "Monetary amount with currency")
    data class MoneyAmount(
        @Schema(description = "The amount value", example = "1254.75")
        val amount: BigDecimal,
        
        @Schema(description = "The currency code", example = "USD")
        val currency: String
    )
    
    /**
     * Transaction count breakdown
     */
    @Schema(description = "Transaction count breakdown")
    data class TransactionCount(
        @Schema(description = "Total number of transactions", example = "1243")
        val total: Long,
        
        @Schema(description = "Number of deposit transactions", example = "856")
        val deposits: Long,
        
        @Schema(description = "Number of withdrawal transactions", example = "387")
        val withdrawals: Long
    )
    
    /**
     * Success rates for different transaction types
     */
    @Schema(description = "Success rates for different transaction types")
    data class SuccessRates(
        @Schema(description = "Overall success rate percentage", example = "94.5")
        val overall: Double,
        
        @Schema(description = "Deposit transactions success rate percentage", example = "96.2")
        val deposits: Double,
        
        @Schema(description = "Withdrawal transactions success rate percentage", example = "91.7")
        val withdrawals: Double,
        
        @Schema(description = "Overall success rate trend change percentage (positive or negative)", example = "2.5")
        val overallTrendChange: Double? = null,
        
        @Schema(description = "Deposit success rate trend change percentage (positive or negative)", example = "1.8")
        val depositsTrendChange: Double? = null,
        
        @Schema(description = "Withdrawal success rate trend change percentage (positive or negative)", example = "-0.7")
        val withdrawalsTrendChange: Double? = null
    )
    
    /**
     * Average transaction values
     */
    @Schema(description = "Average transaction value data")
    data class AverageTransactionValue(
        @Schema(description = "Average value for deposit transactions", example = "180.28")
        val deposits: BigDecimal,
        
        @Schema(description = "Average value for withdrawal transactions", example = "118.01")
        val withdrawals: BigDecimal,
        
        @Schema(description = "Currency code", example = "USD")
        val currency: String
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
    
    /**
     * DTO for time series metrics
     */
    @Schema(description = "Time series metrics response")
    data class TimeSeriesResponse(
        @Schema(description = "The metric being measured", example = "volume")
        val metric: String,
        
        @Schema(description = "The time period grouping", example = "day")
        val period: String,
        
        @Schema(description = "The currency code", example = "USD")
        val currency: String,
        
        @Schema(description = "The time series data points")
        val data: List<TimeSeriesDataPoint>,
        
        @Schema(description = "Date range for the data")
        val dateRange: DateRange
    )
    
    /**
     * DTO for transaction counts by status
     */
    @Schema(description = "Transaction counts by status response")
    data class TransactionStatusCountResponse(
        @Schema(description = "Transaction counts by status")
        val statusCounts: List<StatusCount>,
        
        @Schema(description = "Total number of transactions for the period", example = "1243")
        val totalCount: Long,
        
        @Schema(description = "Date range for the data")
        val dateRange: DateRange
    )
    
    /**
     * Status count data
     */
    @Schema(description = "Count data for a transaction status")
    data class StatusCount(
        @Schema(description = "Transaction status", example = "COMPLETED")
        val status: TransactionStatus,
        
        @Schema(description = "Number of transactions with this status", example = "865")
        val count: Long,
        
        @Schema(description = "Percentage of total transactions", example = "69.6")
        val percentage: Double
    )
    
    /**
     * Time series data point
     */
    @Schema(description = "Time series data point")
    data class TimeSeriesDataPoint(
        @Schema(description = "The date for this data point", example = "2025-05-01")
        val date: String,
        
        @Schema(description = "The metric value", example = "5204.75")
        val value: BigDecimal
    )
    
    /**
     * DTO for payment provider analytics
     */
    @Schema(description = "Payment provider analytics response")
    data class ProviderAnalyticsResponse(
        @Schema(description = "Analytics per payment provider")
        val providers: List<ProviderMetrics>,
        
        @Schema(description = "Currency code for monetary values", example = "USD")
        val currency: String,
        
        @Schema(description = "Date range for the data")
        val dateRange: DateRange
    )
    
    /**
     * Payment provider metrics
     */
    @Schema(description = "Metrics for a payment provider")
    data class ProviderMetrics(
        @Schema(description = "Payment provider ID", example = "1")
        val id: Long,
        
        @Schema(description = "Payment provider name", example = "Transkacia")
        val name: String,
        
        @Schema(description = "Payment provider code", example = "TKC_H2H")
        val code: String,
        
        @Schema(description = "Number of transactions processed", example = "752")
        val transactionCount: Long,
        
        @Schema(description = "Total transaction volume", example = "89540.50")
        val volume: BigDecimal,
        
        @Schema(description = "Success rate percentage", example = "97.5")
        val successRate: Double,
        
        @Schema(description = "Success rate trend change percentage (positive or negative)", example = "2.5")
        val successRateTrendChange: Double? = null,
        
        @Schema(description = "Average transaction processing time in seconds", example = "1.2")
        val averageProcessingTime: Double
    )
    
    /**
     * DTO for currency analytics
     */
    @Schema(description = "Currency analytics response")
    data class CurrencyAnalyticsResponse(
        @Schema(description = "Analytics per currency")
        val currencies: List<CurrencyMetrics>,
        
        @Schema(description = "Date range for the data")
        val dateRange: DateRange
    )
    
    /**
     * Currency metrics
     */
    @Schema(description = "Metrics for a currency")
    data class CurrencyMetrics(
        @Schema(description = "Currency code", example = "USD")
        val code: String,
        
        @Schema(description = "Number of transactions", example = "845")
        val transactionCount: Long,
        
        @Schema(description = "Total transaction volume", example = "125780.50")
        val volume: BigDecimal,
        
        @Schema(description = "Percentage of total volume", example = "78.5")
        val percentage: Double
    )
    
    /**
     * DTO for customer analytics
     */
    @Schema(description = "Customer analytics response")
    data class CustomerAnalyticsResponse(
        @Schema(description = "New vs returning customer breakdown")
        val newVsReturning: NewVsReturning,
        
        @Schema(description = "Top customers by transaction volume")
        val topCustomers: List<CustomerMetrics>,
        
        @Schema(description = "Payment method preferences")
        val paymentMethodPreferences: List<PaymentMethodMetrics>,
        
        @Schema(description = "Date range for the data")
        val dateRange: DateRange
    )
    
    /**
     * New vs returning customer breakdown
     */
    @Schema(description = "New vs returning customer breakdown")
    data class NewVsReturning(
        @Schema(description = "Percentage of new customers", example = "45")
        val new: Int,
        
        @Schema(description = "Percentage of returning customers", example = "55")
        val returning: Int
    )
    
    /**
     * Customer metrics
     */
    @Schema(description = "Metrics for a customer")
    data class CustomerMetrics(
        @Schema(description = "Customer ID", example = "cust_12345")
        val customerId: String,
        
        @Schema(description = "Customer email", example = "customer@example.com")
        val email: String,
        
        @Schema(description = "Number of transactions", example = "8")
        val transactionCount: Int,
        
        @Schema(description = "Total amount spent", example = "1250.75")
        val totalSpent: BigDecimal,
        
        @Schema(description = "Currency code", example = "USD")
        val currency: String,
        
        @Schema(description = "Date of first transaction", example = "2024-12-15T09:30:00Z")
        val firstTransactionDate: ZonedDateTime,
        
        @Schema(description = "Date of last transaction", example = "2025-05-10T14:25:00Z")
        val lastTransactionDate: ZonedDateTime
    )
    
    /**
     * Payment method metrics
     */
    @Schema(description = "Metrics for a payment method")
    data class PaymentMethodMetrics(
        @Schema(description = "Payment method name", example = "credit_card")
        val method: String,
        
        @Schema(description = "Number of transactions", example = "65")
        val count: Int,
        
        @Schema(description = "Percentage of total", example = "65.0")
        val percentage: Double
    )
    
    /**
     * DTO for error analytics
     */
    @Schema(description = "Error analytics response")
    data class ErrorAnalyticsResponse(
        @Schema(description = "Overall error rate percentage", example = "5.2")
        val errorRate: Double,
        
        @Schema(description = "Total number of errors", example = "65")
        val totalErrors: Int,
        
        @Schema(description = "Breakdown of errors by error code")
        val errorsByCode: List<ErrorCodeMetrics>,
        
        @Schema(description = "Breakdown of errors by payment provider")
        val errorsByProvider: List<ErrorProviderMetrics>,
        
        @Schema(description = "Date range for the data")
        val dateRange: DateRange
    )
    
    /**
     * Error code metrics
     */
    @Schema(description = "Metrics for an error code")
    data class ErrorCodeMetrics(
        @Schema(description = "Error code", example = "insufficient_funds")
        val code: String,
        
        @Schema(description = "Number of occurrences", example = "28")
        val count: Int,
        
        @Schema(description = "Percentage of total errors", example = "43.1")
        val percentage: Double
    )
    
    /**
     * Error provider metrics
     */
    @Schema(description = "Metrics for errors by provider")
    data class ErrorProviderMetrics(
        @Schema(description = "Provider name", example = "Transkacia")
        val provider: String,
        
        @Schema(description = "Number of errors", example = "38")
        val count: Int,
        
        @Schema(description = "Percentage of total errors", example = "58.5")
        val percentage: Double
    )
    
    /**
     * DTO for webhook analytics
     */
    @Schema(description = "Webhook notification analytics response")
    data class WebhookAnalyticsResponse(
        @Schema(description = "Total number of webhook notifications", example = "1243")
        val totalNotifications: Int,
        
        @Schema(description = "Success rate percentage", example = "98.2")
        val successRate: Double,
        
        @Schema(description = "Number of successful notifications", example = "1220")
        val successCount: Int,
        
        @Schema(description = "Number of failed notifications", example = "23")
        val failureCount: Int,
        
        @Schema(description = "Total number of retry attempts", example = "15")
        val retryCount: Int,
        
        @Schema(description = "Average number of retries per failed notification", example = "2.3")
        val averageRetries: Double,
        
        @Schema(description = "Breakdown by transaction status")
        val byStatus: List<StatusMetrics>,
        
        @Schema(description = "Date range for the data")
        val dateRange: DateRange
    )
    
    /**
     * Status metrics
     */
    @Schema(description = "Metrics for a status")
    data class StatusMetrics(
        @Schema(description = "Status name", example = "COMPLETED")
        val status: String,
        
        @Schema(description = "Number of occurrences", example = "980")
        val count: Int,
        
        @Schema(description = "Percentage of total", example = "78.8")
        val percentage: Double
    )
}