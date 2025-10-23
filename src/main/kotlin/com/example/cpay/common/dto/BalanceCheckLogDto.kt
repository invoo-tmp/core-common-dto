package com.example.cpay.common.dto

import com.fasterxml.jackson.databind.JsonNode
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

data class BalanceCheckLogDto(
    val id: Long,
    val sessionId: UUID,
    val customerId: Long,
    val merchantId: Long,
    val balanceUrl: String,
    val requestTimestamp: LocalDateTime,
    val responseTimestamp: LocalDateTime?,
    val responseTimeMs: Int?,
    val httpStatusCode: Int?,
    val success: Boolean,
    val balanceAmount: BigDecimal?,
    val wageredAmount: BigDecimal?,
    val currency: String?,
    val errorMessage: String?,
    val requestHeaders: JsonNode?,
    val responseBody: String?,
    val createdAt: LocalDateTime
)

data class BalanceCheckLogSummaryDto(
    val id: Long,
    val sessionId: UUID,
    val requestTimestamp: LocalDateTime,
    val responseTimeMs: Int?,
    val httpStatusCode: Int?,
    val success: Boolean,
    val balanceAmount: BigDecimal?,
    val currency: String?,
    val errorMessage: String?
)