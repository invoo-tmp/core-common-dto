package com.example.cpay.common.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size
import java.time.LocalDateTime

// Request DTOs
data class CreateTranslationKeyRequest(
    @field:NotBlank(message = "Key code is required")
    @field:Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Key code must contain only letters, numbers, and underscores")
    @field:Size(max = 100, message = "Key code must not exceed 100 characters")
    val keyCode: String,
    
    @field:Size(max = 500, message = "Description must not exceed 500 characters")
    val description: String? = null
)

data class UpdateTranslationKeyRequest(
    @field:Size(max = 500, message = "Description must not exceed 500 characters")
    val description: String? = null
)

data class SetTranslationRequest(
    @field:NotBlank(message = "Translation value is required")
    val translationValue: String
)

// Response DTOs
data class TranslationKeyResponse(
    val id: Long,
    val keyCode: String,
    val description: String?,
    val translationsCount: Int,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

data class TranslationKeyDetailResponse(
    val id: Long,
    val keyCode: String,
    val description: String?,
    val translations: List<TranslationResponse>,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

data class TranslationResponse(
    val id: Long,
    val languageCode: String,
    val translationValue: String,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)