package com.example.cpay.common.dto

// ENTITY_MAPPER: import com.example.cpay.model.transaction.WebhookLog
import com.fasterxml.jackson.annotation.JsonInclude
import java.time.ZonedDateTime

/**
 * Data Transfer Object for webhook log information included in notifications.
 * This represents raw webhook data received from payment providers.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
data class WebhookLogDto(
    val id: Long?,
    val providerName: String,
    val transactionId: String,
    val status: String,
    val externalId: String?,
    val payload: String,  // Raw JSON payload from provider
    val payloadSummary: String,
    val errorCode: String?,
    val errorMessage: String?,
    val processingSuccess: Boolean,
    val processingMessage: String?,
    val createdAt: ZonedDateTime
)