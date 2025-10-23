package com.example.cpay.common.dto

/**
 * Standardized error response format for all API errors.
 *
 * @property status Always "ERROR" for error responses
 * @property code A specific error code that can be used by clients to identify the error type
 * @property message A human-readable error message
 * @property traceId The distributed tracing ID for correlating logs with errors (null if tracing not available)
 * @property details Additional error details, can be used for field-level validation errors
 */
data class ErrorResponse(
    val status: String = "ERROR",
    val code: String,
    val message: String,
    val traceId: String? = null,
    val details: Any? = null
)