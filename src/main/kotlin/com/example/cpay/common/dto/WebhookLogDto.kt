package com.example.cpay.common.dto

import com.example.cpay.model.transaction.WebhookLog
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
) {
    companion object {
        fun fromEntity(entity: WebhookLog): WebhookLogDto {
            return WebhookLogDto(
                id = entity.id,
                providerName = entity.providerName,
                transactionId = entity.transactionId,
                status = entity.status,
                externalId = entity.externalId,
                payload = entity.payload,
                payloadSummary = entity.payloadSummary,
                errorCode = entity.errorCode,
                errorMessage = entity.errorMessage,
                processingSuccess = entity.processingSuccess,
                processingMessage = entity.processingMessage,
                createdAt = entity.createdAt
            )
        }
    }
}