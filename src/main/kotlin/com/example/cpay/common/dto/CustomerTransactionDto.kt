package com.example.cpay.common.dto

import com.example.cpay.model.transaction.TransactionStatus
import com.example.cpay.model.transaction.TransactionType
import com.fasterxml.jackson.annotation.JsonInclude
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

// Filter DTO
data class CustomerTransactionFilter(
    val customerId: UUID,
    val status: TransactionStatus? = null,
    val type: TransactionType? = null,
    val paymentMethod: String? = null,
    val currency: String? = null,
    val minAmount: BigDecimal? = null,
    val maxAmount: BigDecimal? = null,
    val startDate: LocalDateTime? = null,
    val endDate: LocalDateTime? = null,
    val searchQuery: String? = null
)

// Transaction DTOs
@JsonInclude(JsonInclude.Include.NON_NULL)
data class CustomerTransactionDto(
    val id: String,
    val transactionId: String,
    val customerId: UUID,
    val merchantId: Long,
    val type: TransactionType,
    val status: TransactionStatus,
    val amount: BigDecimal,
    val currency: String,
    val paymentMethod: String?,
    val paymentProvider: String?,
    val cardLast4: String?,
    val cardBrand: String?,
    val description: String?,
    val referenceId: String?,
    val failureReason: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val completedAt: LocalDateTime?,
    val metadata: Map<String, Any>?
)

// Page Response
data class CustomerTransactionPageResponse(
    val content: List<CustomerTransactionDto>,
    val totalElements: Long,
    val totalPages: Int,
    val page: Int,
    val size: Int,
    val first: Boolean,
    val last: Boolean,
    val summary: TransactionPageSummary
)

data class TransactionPageSummary(
    val totalAmount: BigDecimal,
    val successfulAmount: BigDecimal,
    val failedAmount: BigDecimal,
    val pendingAmount: BigDecimal,
    val transactionCount: Int,
    val successfulCount: Int,
    val failedCount: Int,
    val pendingCount: Int
)

// Summary DTOs
data class CustomerTransactionSummaryDto(
    val customerId: UUID,
    val period: String?,
    val totalTransactions: Long,
    val successfulTransactions: Long,
    val failedTransactions: Long,
    val pendingTransactions: Long,
    val totalAmount: BigDecimal,
    val successfulAmount: BigDecimal,
    val failedAmount: BigDecimal,
    val averageTransactionAmount: BigDecimal,
    val largestTransaction: BigDecimal,
    val smallestTransaction: BigDecimal,
    val successRate: Double,
    val failureRate: Double,
    val currencyBreakdown: List<CurrencyBreakdownDto>,
    val typeBreakdown: List<TypeBreakdownDto>,
    val statusBreakdown: List<StatusBreakdownDto>
)

data class CurrencyBreakdownDto(
    val currency: String,
    val totalAmount: BigDecimal,
    val transactionCount: Long,
    val percentage: Double
)

data class TypeBreakdownDto(
    val type: TransactionType,
    val totalAmount: BigDecimal,
    val transactionCount: Long,
    val percentage: Double
)

data class StatusBreakdownDto(
    val status: TransactionStatus,
    val transactionCount: Long,
    val percentage: Double
)

// Analytics DTOs
data class CustomerTransactionAnalyticsDto(
    val customerId: UUID,
    val period: Int,
    val metrics: TransactionMetrics,
    val trends: TransactionTrends,
    val patterns: TransactionPatterns,
    val riskIndicators: RiskIndicators
)

data class TransactionMetrics(
    val totalVolume: BigDecimal,
    val averageDailyVolume: BigDecimal,
    val peakDayVolume: BigDecimal,
    val peakDayDate: LocalDateTime?,
    val totalTransactions: Long,
    val averageDailyTransactions: Double,
    val uniquePaymentMethods: Int,
    val uniqueCurrencies: Int,
    val refundRate: Double,
    val chargebackRate: Double
)

data class TransactionTrends(
    val volumeTrend: Double, // Percentage change
    val countTrend: Double,
    val successRateTrend: Double,
    val averageAmountTrend: Double,
    val growthRate: Double
)

data class TransactionPatterns(
    val peakHours: List<Int>,
    val peakDays: List<String>,
    val preferredPaymentMethod: String?,
    val preferredCurrency: String?,
    val typicalTransactionSize: String, // SMALL, MEDIUM, LARGE
    val transactionFrequency: String // LOW, MEDIUM, HIGH
)

data class RiskIndicators(
    val rapidVelocityIncrease: Boolean,
    val unusualAmountDetected: Boolean,
    val multipleFailedTransactions: Boolean,
    val crossBorderTransactions: Int,
    val highRiskPaymentMethods: Int,
    val suspiciousPatterns: List<String>
)

// Trends DTOs
data class CustomerTransactionTrendsDto(
    val customerId: UUID,
    val period: String,
    val dataPoints: List<TrendDataPoint>,
    val summary: TrendSummary
)

data class TrendDataPoint(
    val date: String,
    val totalAmount: BigDecimal,
    val successfulAmount: BigDecimal,
    val failedAmount: BigDecimal,
    val transactionCount: Int,
    val successfulCount: Int,
    val failedCount: Int,
    val averageAmount: BigDecimal
)

data class TrendSummary(
    val highestVolume: BigDecimal,
    val lowestVolume: BigDecimal,
    val averageVolume: BigDecimal,
    val volatility: Double,
    val trend: String // INCREASING, DECREASING, STABLE
)

// Velocity DTOs
data class CustomerTransactionVelocityDto(
    val customerId: UUID,
    val currentHour: VelocityMetrics,
    val last24Hours: VelocityMetrics,
    val last7Days: VelocityMetrics,
    val last30Days: VelocityMetrics,
    val velocityScore: Int,
    val velocityLevel: String, // LOW, NORMAL, HIGH, CRITICAL
    val alerts: List<VelocityAlert>
)

data class VelocityMetrics(
    val transactionCount: Int,
    val totalAmount: BigDecimal,
    val uniqueCards: Int,
    val uniqueIPs: Int,
    val failedAttempts: Int,
    val averageTimeBetweenTransactions: Long? // in seconds
)

data class VelocityAlert(
    val type: String,
    val severity: String,
    val message: String,
    val threshold: String,
    val currentValue: String
)

// Payment Method Breakdown
data class PaymentMethodBreakdownDto(
    val paymentMethod: String,
    val displayName: String,
    val transactionCount: Long,
    val totalAmount: BigDecimal,
    val successfulCount: Long,
    val failedCount: Long,
    val percentage: Double,
    val successRate: Double,
    val averageAmount: BigDecimal
)