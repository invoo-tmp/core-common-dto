package com.example.cpay.common.dto

import com.fasterxml.jackson.annotation.JsonInclude
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

/**
 * Data Transfer Objects for webhook operations
 */
class WebhookDto {

    /**
     * Request DTO for incoming webhooks from payment providers
     */
    data class Request(
        /**
         * The payment provider code
         */
        @field:Size(max = 50, message = "Provider code cannot exceed 50 characters")
        val provider: String? = null,
        
        /**
         * The transaction ID in our system
         */
        @field:NotBlank(message = "Transaction ID is required")
        @field:Size(max = 36, message = "Transaction ID cannot exceed 36 characters")
        val transactionId: String,
        
        /**
         * The transaction status from the payment provider
         */
        @field:NotBlank(message = "Status is required")
        @field:Size(max = 255, message = "Status cannot exceed 255 characters")
        val status: String,
        
        /**
         * The external ID from the payment provider
         */
        @field:Size(max = 100, message = "External ID cannot exceed 100 characters")
        val externalId: String? = null,
        
        /**
         * Error code if the transaction failed
         */
        @field:Size(max = 50, message = "Error code cannot exceed 50 characters")
        val errorCode: String? = null,
        
        /**
         * Error message if the transaction failed
         */
        @field:Size(max = 255, message = "Error message cannot exceed 255 characters")
        val errorMessage: String? = null,
        
        /**
         * Additional metadata from the payment provider
         */
        val metadata: Map<String, Any>? = null
    )

    /**
     * Response DTO for webhook processing result
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    data class Response(
        /**
         * Status of the webhook processing (SUCCESS or ERROR)
         */
        val status: String,
        
        /**
         * Error or success code
         */
        val code: String,
        
        /**
         * User-friendly message
         */
        val message: String,
        
        /**
         * Transaction ID (only included in success responses)
         */
        val transactionId: String? = null,
        
        /**
         * Updated transaction status (only included in success responses)
         */
        val transactionStatus: String? = null
    )
    
    /**
     * Response DTO for webhook manual retry operation
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    data class RetryResponse(
        /**
         * Status of the retry operation (SUCCESS or ERROR)
         */
        val status: String,
        
        /**
         * Success or error code
         */
        val code: String,
        
        /**
         * User-friendly message
         */
        val message: String,
        
        /**
         * Transaction ID that the webhook was for
         */
        val transactionId: String? = null,
        
        /**
         * New outgoing hook log ID if retry was successful
         */
        val newLogId: Long? = null
    )
}