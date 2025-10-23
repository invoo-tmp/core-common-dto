package com.example.cpay.common.dto

import java.time.ZonedDateTime

data class FraudAnalysisDto(
    val id: Long,
    val transactionId: String,
    val visitorId: String,
    val requestId: String?,
    val riskScore: Int,
    val riskLevel: String,
    val confidence: Double,
    val isBot: Boolean,
    val botProbability: Double,
    val fraudFlags: List<String>,
    val signals: Map<String, Any>,
    val recommendation: String,
    val reasons: List<String>,
    val securityAction: String,
    val ipAddress: String?,
    val userAgent: String?,
    val velocityTransactionsHour: Int?,
    val velocityTransactionsDay: Int?,
    val velocityFailedAttempts: Int?,
    val velocityUniqueCards: Int?,
    val reviewNote: String?,
    val reviewedAt: ZonedDateTime?,
    val reviewedBy: String?,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime
)

data class FraudStatisticsDto(
    val totalAnalyses: Long,
    val blockedTransactions: Long,
    val manualReviewRequired: Long,
    val averageRiskScore: Double,
    val riskLevelDistribution: Map<String, Long>,
    val topFraudFlags: List<FraudFlagCountDto>,
    val fraudTrend: List<Map<String, Any>>
)

data class FraudFlagCountDto(
    val flag: String,
    val count: Long
)

data class HighRiskVisitorDto(
    val visitorId: String,
    val transactionCount: Long,
    val averageRiskScore: Double,
    val totalBlocked: Long,
    val lastSeenAt: ZonedDateTime,
    val commonFraudFlags: List<String>
)

data class UpdateSecurityActionRequest(
    val action: String,
    val reviewNote: String? = null
)

data class TransactionWithFraudAnalysisDto(
    val transaction: TransactionDto.DetailedTransactionDto,
    val fraudAnalysis: FraudAnalysisDto?
)