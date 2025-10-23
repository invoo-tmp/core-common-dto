package com.example.cpay.common.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

/**
 * Data Transfer Objects for API client authentication
 */
object ApiAuthDto {
    
    /**
     * Request DTO for API client authentication
     */
    data class LoginRequest(
        @field:NotBlank(message = "Client ID is required")
        @field:Size(min = 36, max = 36, message = "Client ID must be 36 characters")
        @JsonProperty("client_id")
        val clientId: String,
        
        @field:NotBlank(message = "Client secret is required")
        @JsonProperty("client_secret")
        val clientSecret: String
    )
    
    /**
     * Response DTO for successful authentication
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    data class LoginResponse(
        @JsonProperty("access_token")
        val accessToken: String,
        
        @JsonProperty("token_type")
        val tokenType: String = "Bearer",
        
        @JsonProperty("expires_in")
        val expiresIn: Long,
        
        @JsonProperty("scope")
        val scope: String? = null
    )
    
    /**
     * Error response DTO for authentication failures
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    data class ErrorResponse(
        val status: String = "error",
        val code: String,
        val message: String,
        val details: Map<String, Any>? = null
    )
}