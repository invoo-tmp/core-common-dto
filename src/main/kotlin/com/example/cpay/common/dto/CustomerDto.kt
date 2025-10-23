package com.example.cpay.common.dto

import com.example.cpay.common.dto.enums.CustomerStatus
import com.example.cpay.common.dto.enums.*
import com.fasterxml.jackson.databind.JsonNode
import jakarta.validation.constraints.*
import java.math.BigDecimal
import java.time.LocalDateTime
import java.time.ZonedDateTime
import java.util.*

// Customer DTOs
data class CustomerListDto(
    val platformCustomerId: UUID,
    val merchantCustomerId: String,
    val fullName: String,
    val email: String?,
    val phone: String?,
    val country: String?,
    val status: CustomerStatus,
    val riskScore: Int,
    val riskLevel: RiskLevel,
    val verificationStatus: VerificationStatus,
    val lifetimeValue: BigDecimal,
    val totalTransactions: Int,
    val lastTransactionAt: ZonedDateTime?,
    val createdAt: LocalDateTime,
    val tags: List<String> = emptyList()
)

data class CustomerDetailDto(
    val platformCustomerId: UUID,
    val merchantId: Long,
    val merchantCustomerId: String,
    val email: String?,
    val firstName: String?,
    val lastName: String?,
    val fullName: String,
    val phone: String?,
    val address: String?,
    val city: String?,
    val state: String?,
    val postalCode: String?,
    val country: String?,
    val status: CustomerStatus,
    val riskScore: Int,
    val riskLevel: RiskLevel,
    val verificationStatus: VerificationStatus,
    val verificationLevel: VerificationLevel,
    val kycCompletedAt: ZonedDateTime?,
    val lastRiskAssessmentAt: ZonedDateTime,
    val lifetimeValue: BigDecimal,
    val totalTransactions: Int,
    val currency: String,
    val firstTransactionAt: ZonedDateTime?,
    val lastTransactionAt: ZonedDateTime?,
    val preferredLanguage: String,
    val timezone: String,
    val fraudFlags: JsonNode?,
    val metadata: JsonNode?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val tags: List<TagDto> = emptyList()
)

data class CustomerCreateDto(
    @field:NotNull(message = "Merchant ID is required")
    val merchantId: Long,
    
    @field:NotBlank(message = "Merchant customer ID is required")
    val merchantCustomerId: String,
    
    @field:Email(message = "Invalid email format")
    val email: String?,
    
    @field:Size(max = 100, message = "First name too long")
    val firstName: String?,
    
    @field:Size(max = 100, message = "Last name too long")
    val lastName: String?,
    
    @field:Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Invalid phone number format")
    val phone: String?,
    
    @field:Size(min = 2, max = 2, message = "Country must be a 2-letter ISO code")
    val country: String?,
    
    val address: String?,
    val city: String?,
    val state: String?,
    val postalCode: String?,
    
    val preferredLanguage: String = "en-US",
    val timezone: String = "UTC",
    
    @field:Size(min = 3, max = 3, message = "Currency must be a 3-letter ISO code")
    val currency: String = "EUR",
    
    val metadata: JsonNode? = null
)

data class CustomerUpdateDto(
    val email: String?,
    val firstName: String?,
    val lastName: String?,
    val phone: String?,
    val country: String?,
    val address: String?,
    val city: String?,
    val state: String?,
    val postalCode: String?,
    val preferredLanguage: String?,
    val timezone: String?,
    val metadata: JsonNode?
)

data class CustomerSearchDto(
    val query: String?,
    val merchantId: Long?,
    val status: CustomerStatus?,
    val riskLevel: RiskLevel?,
    val verificationStatus: VerificationStatus?,
    val minLifetimeValue: BigDecimal?,
    val maxLifetimeValue: BigDecimal?,
    val hasTransactions: Boolean?,
    val createdAfter: LocalDateTime?,
    val createdBefore: LocalDateTime?
)

// Risk Profile DTOs
data class CustomerRiskProfileDto(
    val customerId: UUID,
    val currentRiskScore: Int,
    val previousRiskScore: Int?,
    val riskLevel: RiskLevel,
    val riskFactors: JsonNode?,
    val velocityMetrics: JsonNode?,
    val behavioralBaseline: JsonNode?,
    val anomalyIndicators: JsonNode?,
    val lastCalculatedAt: ZonedDateTime,
    val calculationVersion: String
)

data class RiskAssessmentRequestDto(
    val customerId: UUID,
    val includeVelocity: Boolean = true,
    val includeBehavioral: Boolean = true,
    val includeDeviceAnalysis: Boolean = true,
    val forceRecalculation: Boolean = false
)

data class RiskAssessmentResultDto(
    val customerId: UUID,
    val riskScore: Int,
    val riskLevel: RiskLevel,
    val factors: List<RiskFactorDto>,
    val recommendations: List<String>,
    val requiresManualReview: Boolean,
    val assessmentId: String,
    val timestamp: ZonedDateTime
)

data class RiskFactorDto(
    val factor: String,
    val impact: Int,
    val description: String,
    val evidence: JsonNode?
)

// Verification DTOs
data class CustomerVerificationDto(
    val id: Long,
    val customerId: UUID,
    val verificationType: VerificationType,
    val status: VerificationStatus,
    val level: VerificationLevel,
    val documents: JsonNode?,
    val checkResults: JsonNode?,
    val reviewNotes: String?,
    val reviewedBy: String?,
    val verifiedAt: ZonedDateTime?,
    val expiresAt: ZonedDateTime?,
    val failureReason: String?,
    val attempts: Int,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime
)

data class VerificationRequestDto(
    @field:NotNull(message = "Customer ID is required")
    val customerId: UUID,
    
    @field:NotNull(message = "Verification type is required")
    val verificationType: VerificationType,
    
    @field:NotNull(message = "Verification level is required")
    val level: VerificationLevel,
    
    val documents: JsonNode?,
    val metadata: JsonNode?
)

data class VerificationUpdateDto(
    val status: VerificationStatus,
    val checkResults: JsonNode?,
    val reviewNotes: String?,
    val failureReason: String?,
    val expiresAt: ZonedDateTime?
)

// Activity Timeline DTOs
data class CustomerActivityDto(
    val id: Long,
    val customerId: UUID,
    val activityType: ActivityType,
    val activityCategory: ActivityCategory,
    val description: String,
    val metadata: JsonNode?,
    val ipAddress: String?,
    val userAgent: String?,
    val performedBy: String?,
    val createdAt: ZonedDateTime
)

data class ActivityFilterDto(
    val customerId: UUID,
    val categories: List<ActivityCategory>?,
    val types: List<ActivityType>?,
    val startDate: ZonedDateTime?,
    val endDate: ZonedDateTime?,
    val performedBy: String?
)

// Fraud Incident DTOs
data class CustomerFraudIncidentDto(
    val id: Long,
    val customerId: UUID,
    val transactionId: String?,
    val incidentType: IncidentType,
    val severity: IncidentSeverity,
    val status: IncidentStatus,
    val description: String?,
    val detectionMethod: DetectionMethod?,
    val lossAmount: BigDecimal?,
    val recoveredAmount: BigDecimal?,
    val investigationNotes: String?,
    val resolvedAt: ZonedDateTime?,
    val resolvedBy: String?,
    val metadata: JsonNode?,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime
)

data class FraudIncidentCreateDto(
    @field:NotNull(message = "Customer ID is required")
    val customerId: UUID,
    
    val transactionId: String?,
    
    @field:NotNull(message = "Incident type is required")
    val incidentType: IncidentType,
    
    @field:NotNull(message = "Severity is required")
    val severity: IncidentSeverity,
    
    val description: String?,
    val detectionMethod: DetectionMethod?,
    val lossAmount: BigDecimal?,
    val metadata: JsonNode?
)

data class FraudIncidentUpdateDto(
    val status: IncidentStatus?,
    val investigationNotes: String?,
    val recoveredAmount: BigDecimal?,
    val metadata: JsonNode?
)

// Analytics DTOs
data class CustomerAnalyticsDto(
    val totalCustomers: Long,
    val activeCustomers: Long,
    val verifiedCustomers: Long,
    val highRiskCustomers: Long,
    val totalLifetimeValue: BigDecimal,
    val averageLifetimeValue: BigDecimal,
    val riskDistribution: Map<RiskLevel, Long>,
    val verificationDistribution: Map<VerificationStatus, Long>,
    val topCountries: List<CountryStatsDto>,
    val recentSignups: Long,
    val churnRate: Double
)

data class CountryStatsDto(
    val country: String,
    val customerCount: Long,
    val totalValue: BigDecimal,
    val averageRiskScore: Double
)

data class CustomerSegmentDto(
    val id: Long,
    val name: String,
    val description: String?,
    val segmentType: SegmentType,
    val criteria: JsonNode,
    val customerCount: Int,
    val isActive: Boolean,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime
)

// Response wrapper
data class CustomerPageResponse(
    val content: List<CustomerListDto>,
    val totalElements: Long,
    val totalPages: Int,
    val page: Int,
    val size: Int,
    val first: Boolean,
    val last: Boolean
)

// WebSocket Event DTOs
enum class CustomerEventType {
    CUSTOMER_CREATED,
    CUSTOMER_UPDATED,
    CUSTOMER_STATUS_CHANGED,
    CUSTOMER_RISK_UPDATED,
    CUSTOMER_VERIFICATION_UPDATED,
    CUSTOMER_TRANSACTION_COMPLETED,
    CUSTOMER_FRAUD_INCIDENT,
    CUSTOMER_ACTIVITY
}

data class CustomerEvent(
    val type: CustomerEventType,
    val customerId: String,
    val merchantId: Long? = null,
    val timestamp: ZonedDateTime,
    val data: Any
)