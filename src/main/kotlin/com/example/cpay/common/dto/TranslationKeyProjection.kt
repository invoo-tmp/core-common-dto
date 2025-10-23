package com.example.cpay.common.dto

import java.time.LocalDateTime

/**
 * Projection interface for translation keys with count
 */
interface TranslationKeyProjection {
    val id: Long
    val keyCode: String
    val description: String?
    val translationsCount: Long
    val createdAt: LocalDateTime
    val updatedAt: LocalDateTime
}