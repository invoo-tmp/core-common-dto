package com.example.cpay.common.dto

import com.example.cpay.model.auth.ApiClient
import com.fasterxml.jackson.annotation.JsonInclude
import java.time.ZonedDateTime

/**
 * DTOs for API Client operations
 */
object ApiClientDto {

    /**
     * Request object for creating a new API client
     */
    data class CreateRequest(
        val name: String,
        val description: String? = null,
        val permissions: String? = null,
        val allowedIps: String? = null,
        val rateLimit: Int? = null,
        val expiresAt: ZonedDateTime? = null
    )

    /**
     * Request object for updating an API client
     */
    data class UpdateRequest(
        val name: String? = null,
        val description: String? = null,
        val permissions: String? = null,
        val allowedIps: String? = null,
        val rateLimit: Int? = null,
        val expiresAt: ZonedDateTime? = null,
        val active: Boolean? = null
    )

    /**
     * Response object for API client details
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    data class Response(
        val id: Long,
        val clientId: String,
        val name: String,
        val description: String?,
        val permissions: String?,
        val allowedIps: String?,
        val rateLimit: Int,
        val expiresAt: ZonedDateTime?,
        val lastUsedAt: ZonedDateTime?,
        val lastUsedIp: String?,
        val active: Boolean,
        val createdAt: ZonedDateTime,
        val updatedAt: ZonedDateTime,
        val createdBy: Long?
    ) {
        companion object {
            fun fromEntity(apiClient: ApiClient): Response {
                return Response(
                    id = apiClient.id!!,
                    clientId = apiClient.clientId,
                    name = apiClient.name,
                    description = apiClient.description,
                    permissions = apiClient.permissions,
                    allowedIps = apiClient.allowedIps,
                    rateLimit = apiClient.rateLimit,
                    expiresAt = apiClient.expiresAt,
                    lastUsedAt = apiClient.lastUsedAt,
                    lastUsedIp = apiClient.lastUsedIp,
                    active = apiClient.active,
                    createdAt = apiClient.createdAt,
                    updatedAt = apiClient.updatedAt,
                    createdBy = apiClient.createdBy
                )
            }
        }
    }

    /**
     * Response object when creating or regenerating an API client,
     * includes the client secret which is only shown once.
     */
    data class CredentialsResponse(
        val id: Long,
        val clientId: String,
        val clientSecret: String,
        val name: String,
        val active: Boolean,
        val expiresAt: ZonedDateTime?
    )
}