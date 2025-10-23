package com.example.cpay.common.dto

import com.fasterxml.jackson.annotation.JsonInclude
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern

/**
 * DTOs for webhook security configuration
 */
object WebhookSecurityDto {

    /**
     * Request DTO for updating webhook security configuration
     */
    data class WebhookSecurityConfigRequest(
        val enabled: Boolean = false,

        @field:Pattern(regexp = "^[a-zA-Z0-9+/=_-]{32,}$", message = "Signing secret must be at least 32 characters and contain only alphanumeric characters, +, /, =, -, and _")
        val signingSecret: String? = null,

        val signatureAlgorithm: String = "HMAC_SHA256",

        @field:NotBlank(message = "Signature header is required")
        val signatureHeader: String = "X-Webhook-Signature",

        @field:NotBlank(message = "Timestamp header is required")
        val timestampHeader: String = "X-Webhook-Timestamp",

        @field:Min(value = 60, message = "Timestamp tolerance must be at least 60 seconds")
        val timestampToleranceSeconds: Long = 300,

        val includeRequestId: Boolean = true,

        @field:NotBlank(message = "Request ID header is required")
        val requestIdHeader: String = "X-Webhook-Request-Id",

        val retryPolicy: RetryPolicyDto = RetryPolicyDto(),

        val ipWhitelist: List<String> = emptyList(),

        val customHeaders: Map<String, String> = emptyMap()
    )

    /**
     * Response DTO for webhook security configuration
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    data class WebhookSecurityConfigResponse(
        val enabled: Boolean,
        val signatureAlgorithm: String,
        val signatureHeader: String,
        val timestampHeader: String,
        val timestampToleranceSeconds: Long,
        val includeRequestId: Boolean,
        val requestIdHeader: String,
        val retryPolicy: RetryPolicyDto,
        val ipWhitelist: List<String>,
        val customHeaders: Map<String, String>,
        val hasSigningSecret: Boolean
    )

    /**
     * DTO for retry policy configuration
     */
    data class RetryPolicyDto(
        @field:Min(value = 0, message = "Max retries must be non-negative")
        val maxRetries: Int = 3,

        @field:Min(value = 1, message = "Initial delay must be at least 1 second")
        val initialDelaySeconds: Long = 5,

        @field:Min(value = 1, message = "Backoff multiplier must be at least 1")
        val backoffMultiplier: Double = 2.0,

        @field:Min(value = 1, message = "Max delay must be at least 1 second")
        val maxDelaySeconds: Long = 300
    )

    /**
     * Request DTO for generating a new webhook signing secret
     */
    data class GenerateSecretRequest(
        val length: Int = 64
    )

    /**
     * Response DTO for generated webhook signing secret
     */
    data class GenerateSecretResponse(
        val secret: String
    )

    /**
     * Request DTO for testing webhook configuration
     */
    data class TestWebhookRequest(
        @field:NotBlank(message = "Test URL is required")
        val url: String,

        val samplePayload: Map<String, Any>? = null
    )

    /**
     * Response DTO for webhook test results
     */
    data class TestWebhookResponse(
        val success: Boolean,
        val statusCode: Int?,
        val headers: Map<String, String>,
        val responseBody: String?,
        val error: String?,
        val signatureGenerated: String?,
        val timestampUsed: Long?
    )
}

// NOTE: Entity conversion methods have been removed from this file
// Recreate them in core_base as extension functions:
// - fun WebhookSecurityConfigRequest.toEntity(): WebhookSecurityConfig
// - fun WebhookSecurityConfig.toResponse(): WebhookSecurityConfigResponse
// - fun RetryPolicyDto.toEntity(): WebhookSecurityConfig.RetryPolicy
